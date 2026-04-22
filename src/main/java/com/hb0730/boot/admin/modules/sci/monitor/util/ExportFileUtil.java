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
import lombok.experimental.UtilityClass;
import org.apache.poi.ss.usermodel.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static org.springframework.security.util.FieldUtils.getFieldValue;

@UtilityClass
public class ExportFileUtil {

    public <T> void exportData(HttpServletResponse response, Map<String, String> values, List<T> dataList) throws IOException {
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
                            value = ((LocalDateTime) fieldValue).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                        } else {
                            value = fieldValue != null ? fieldValue.toString() : null;
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException("获取字段值失败", e);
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

    private void setExcelResponseProp(HttpServletResponse response, String rawFileName) throws UnsupportedEncodingException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode(rawFileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
    }

    // 自动列宽处理器
    static class AutoColumnWidthHandler extends AbstractColumnWidthStyleStrategy {

        @Override
        protected void setColumnWidth(WriteSheetHolder writeSheetHolder, List<WriteCellData<?>> cellDataList,
                                      Cell cell, Head head, Integer relativeRowIndex, Boolean isHead) {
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
                    // 超长内容固定最大列宽，依赖自动换行展示
                    columnWidth = maxColumnWidth;
                } else if (cellValue.length() > 20) {
                    // 中等长度适当放宽
                    columnWidth = cellValue.length() * 2 + 10;
                } else {
                    // 正常长度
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