package com.hb0730.boot.admin.modules.sci.monitor.util;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.metadata.Head;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.write.handler.WriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.AbstractColumnWidthStyleStrategy;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import lombok.experimental.UtilityClass;
import org.apache.poi.ss.usermodel.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.springframework.security.util.FieldUtils.getFieldValue;

@UtilityClass
public class ExportFileUtil {

    /**
     * 通用导出方法
     *
     * @param response      响应对象
     * @param sciExportBo   导出参数，包含 query 和 values
     * @param queryFunction 查询函数，例如：query -> this.baseMapper.queryPage(null, query)
     * @param <Q>           查询条件类型
     * @param <T>           导出数据实体类型
     */
    public <Q, T> void exportByQuery(
            HttpServletResponse response,
            SciExportBo<Q> sciExportBo,
            Function<Q, List<T>> queryFunction
    ) {
        try {
            if (sciExportBo == null) {
                throw new RuntimeException("导出参数不能为空");
            }

            if (sciExportBo.getValues() == null || sciExportBo.getValues().isEmpty()) {
                throw new RuntimeException("导出字段不能为空");
            }

            Q query = sciExportBo.getQuery();

            List<T> dataList = queryFunction.apply(query);

            exportData(response, sciExportBo.getValues(), dataList);
        } catch (IOException e) {
            throw new RuntimeException("导出文件失败", e);
        }
    }

    /**
     * 真正执行 Excel 导出的公共方法
     *
     * @param response 响应对象
     * @param values   导出字段
     * @param dataList 导出数据
     * @param <T>      数据类型
     * @throws IOException IO异常
     */
    public <T> void exportData(
            HttpServletResponse response,
            Map<String, String> values,
            List<T> dataList
    ) throws IOException {
        setExcelResponseProp(response, "导出文件");

        // 表头处理
        List<List<String>> head = values.entrySet().stream()
                .map(entry -> Collections.singletonList(entry.getValue()))
                .collect(Collectors.toList());

        // 数据处理
        List<List<String>> data = new ArrayList<>();

        if (dataList != null && !dataList.isEmpty()) {
            for (T dataItem : dataList) {
                List<String> row = new ArrayList<>();

                for (String field : values.keySet()) {
                    String value = null;

                    try {
                        Object fieldValue = getFieldValue(dataItem, field);

                        if (fieldValue instanceof String) {
                            value = (String) fieldValue;
                        } else if (fieldValue instanceof LocalDateTime) {
                            value = ((LocalDateTime) fieldValue)
                                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                        } else {
                            value = fieldValue != null ? fieldValue.toString() : null;
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException("获取字段值失败：" + field, e);
                    }

                    row.add(value);
                }

                data.add(row);
            }
        }

        // 写入 Excel 文件
        EasyExcel.write(response.getOutputStream())
                .head(head)
                .excelType(ExcelTypeEnum.XLSX)
                .sheet("Sheet1")
                .registerWriteHandler(getHorizontalCellStyleStrategy((short) 10))
                .registerWriteHandler(new CustomHandler())
                .registerWriteHandler(new AutoColumnWidthHandler())
                .doWrite(data);
    }

    /**
     * 设置单元格样式
     */
    private static WriteHandler getHorizontalCellStyleStrategy(short fontHeightInPoints) {
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();

        contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
        contentWriteCellStyle.setBorderTop(BorderStyle.NONE);

        WriteFont contentWriteFont = new WriteFont();
        contentWriteFont.setFontName("宋体");
        contentWriteFont.setFontHeightInPoints(fontHeightInPoints);
        contentWriteFont.setBold(false);

        contentWriteCellStyle.setWriteFont(contentWriteFont);
        contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        contentWriteCellStyle.setWrapped(true);

        return new HorizontalCellStyleStrategy(null, contentWriteCellStyle);
    }

    /**
     * 设置响应头
     */
    private void setExcelResponseProp(
            HttpServletResponse response,
            String rawFileName
    ) throws UnsupportedEncodingException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");

        String fileName = URLEncoder.encode(rawFileName, "UTF-8")
                .replaceAll("\\+", "%20");

        response.setHeader(
                "Content-disposition",
                "attachment;filename*=utf-8''" + fileName + ".xlsx"
        );
    }

    /**
     * 自动列宽处理器
     */
    static class AutoColumnWidthHandler extends AbstractColumnWidthStyleStrategy {

        @Override
        protected void setColumnWidth(
                WriteSheetHolder writeSheetHolder,
                List<WriteCellData<?>> cellDataList,
                Cell cell,
                Head head,
                Integer relativeRowIndex,
                Boolean isHead
        ) {
            Sheet sheet = writeSheetHolder.getSheet();
            int columnIndex = cell.getColumnIndex();

            int maxColumnWidth = 80;
            int minColumnWidth = 10;

            int columnWidth;

            if (isHead) {
                columnWidth = head.getHeadNameList().get(0).length() * 2 + 4;
            } else {
                String cellValue = cell.getStringCellValue();

                if (cellValue == null || cellValue.isEmpty()) {
                    columnWidth = minColumnWidth;
                } else if (cellValue.length() > 50) {
                    columnWidth = maxColumnWidth;
                } else if (cellValue.length() > 20) {
                    columnWidth = cellValue.length() * 2 + 10;
                } else {
                    columnWidth = cellValue.length() * 2 + 4;
                }
            }

            int currentWidth = sheet.getColumnWidth(columnIndex) / 256;

            int finalWidth = Math.max(currentWidth, columnWidth);
            finalWidth = Math.min(finalWidth, maxColumnWidth);
            finalWidth = Math.max(finalWidth, minColumnWidth);

            sheet.setColumnWidth(columnIndex, finalWidth * 256);
        }
    }
}