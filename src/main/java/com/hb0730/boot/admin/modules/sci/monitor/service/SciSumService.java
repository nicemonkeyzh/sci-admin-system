package com.hb0730.boot.admin.modules.sci.monitor.service;

import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.modules.sci.monitor.mapper.SciSumMapper;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciSum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SciSumService extends BaseServiceImpl<SciSumMapper, SciSum> {

    public List<SciSum> pageDetailByYear(String year) {
        return this.baseMapper.selectDetailByYear(year);
    }

    public List<SciSum> pageCensusByYear(String year) {
        return this.baseMapper.selectCensusByYear(year);
    }

    // =========================================================================
    // 明细表导出
    // 对应模板：安阳师范学院{year}年度科研业绩点和学术成果奖励明细汇总表.xlsx
    //
    // 结构：
    //   第1行：合并标题（跨12列）
    //   第2行：填表人签字（0-5列） | 公示时间（6-11列）
    //   第3行：列头 部门/类型/题目/第一作者/工号/发表时间/刊物来源/刊物类型/备注/业绩点/科研奖金/签名
    //   数据行：每条 SciSum 一行，签名列留空
    //   末尾行：合计行（业绩点、科研奖金汇总）
    // =========================================================================

    private static final int D_COL_DEPT   = 0;   // 部门
    private static final int D_COL_TYPE   = 1;   // 类型
    private static final int D_COL_TITLE  = 2;   // 题目
    private static final int D_COL_AUTHOR = 3;   // 第一作者
    private static final int D_COL_NO     = 4;   // 工号
    private static final int D_COL_TIME   = 5;   // 发表/出版时间
    private static final int D_COL_SOURCE = 6;   // 发表刊物/项目来源
    private static final int D_COL_LEVEL  = 7;   // 刊物类型
    private static final int D_COL_REMARK = 8;   // 备注
    private static final int D_COL_POINT  = 9;   // 业绩点（个）
    private static final int D_COL_BONUS  = 10;  // 科研奖金(万)
    private static final int D_COL_SIGN   = 11;  // 签名
    private static final int D_TOTAL_COLS = 12;

    /**
     * 导出科研业绩明细表
     *
     * @param response HttpServletResponse
     * @param year     年度，如 "2020"
     */
    public void exportDetail(HttpServletResponse response, String year) {
        List<SciSum> list = this.baseMapper.selectDetailByYear(year);
        setResponseHeader(response, year + "年度科研业绩点和学术成果奖励明细汇总表.xlsx");

        try (XSSFWorkbook wb = new XSSFWorkbook();
             OutputStream out = response.getOutputStream()) {

            Sheet sheet = wb.createSheet(year + "年度明细");

            // 列宽
            sheet.setColumnWidth(D_COL_DEPT,   16 * 256);
            sheet.setColumnWidth(D_COL_TYPE,   12 * 256);
            sheet.setColumnWidth(D_COL_TITLE,  36 * 256);
            sheet.setColumnWidth(D_COL_AUTHOR, 10 * 256);
            sheet.setColumnWidth(D_COL_NO,      9 * 256);
            sheet.setColumnWidth(D_COL_TIME,   14 * 256);
            sheet.setColumnWidth(D_COL_SOURCE, 22 * 256);
            sheet.setColumnWidth(D_COL_LEVEL,  22 * 256);
            sheet.setColumnWidth(D_COL_REMARK, 14 * 256);
            sheet.setColumnWidth(D_COL_POINT,  12 * 256);
            sheet.setColumnWidth(D_COL_BONUS,  14 * 256);
            sheet.setColumnWidth(D_COL_SIGN,   14 * 256);

            CellStyle titleStyle = buildTitleStyle(wb);
            CellStyle signStyle  = buildSignStyle(wb);
            CellStyle headStyle  = buildHeadStyle(wb);
            CellStyle dataStyle  = buildDataStyle(wb);
            CellStyle totalStyle = buildTotalStyle(wb);

            int rowIdx = 0;

            // 第1行：合并标题
            Row titleRow = sheet.createRow(rowIdx++);
            titleRow.setHeightInPoints(28);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("安阳师范学院" + year + "年度科研业绩点和学术成果奖励明细汇总表");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, D_TOTAL_COLS - 1));

            // 第2行：填表人签字（0-5） + 公示时间（6-11）
            Row signRow = sheet.createRow(rowIdx++);
            signRow.setHeightInPoints(20);
            Cell signCell = signRow.createCell(0);
            signCell.setCellValue("填表人签字： ");
            signCell.setCellStyle(signStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));
            Cell pubCell = signRow.createCell(6);
            pubCell.setCellValue("公示时间：");
            pubCell.setCellStyle(signStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 6, D_TOTAL_COLS - 1));

            // 第3行：列头
            Row headRow = sheet.createRow(rowIdx++);
            headRow.setHeightInPoints(18);
            String[] headers = {
                    "部门", "类型", "题目", "第一作者", "工号",
                    "发表/出版时间", "发表刊物/项目来源", "刊物类型", "备注",
                    "业绩点（个）", "科研奖金(万)", "签名"
            };
            for (int i = 0; i < headers.length; i++) {
                Cell c = headRow.createCell(i);
                c.setCellValue(headers[i]);
                c.setCellStyle(headStyle);
            }

            // 数据行
            double totalPoint = 0;
            double totalBonus = 0;

            for (SciSum sci : list) {
                Row row = sheet.createRow(rowIdx++);
                row.setHeightInPoints(16);

                setCell(row, D_COL_DEPT,   sci.getDepartment(), dataStyle);
                setCell(row, D_COL_TYPE,   sci.getType(),       dataStyle);
                setCell(row, D_COL_TITLE,  sci.getTitle(),      dataStyle);
                setCell(row, D_COL_AUTHOR, sci.getNickname(),   dataStyle);
                setCell(row, D_COL_NO,     sci.getUsername(),   dataStyle);
                setCell(row, D_COL_TIME,   sci.getSumTime(),    dataStyle);
                setCell(row, D_COL_SOURCE, sci.getSumName(),    dataStyle);
                setCell(row, D_COL_LEVEL,  sci.getLevel(),      dataStyle);
                setCell(row, D_COL_REMARK, sci.getRemark(),     dataStyle);

                double point = parseDouble(sci.getPoint());
                setCellNum(row, D_COL_POINT, point, dataStyle);
                totalPoint += point;

                double bonus = sci.getBonus() == null ? 0d : sci.getBonus();
                setCellNum(row, D_COL_BONUS, bonus, dataStyle);
                totalBonus += bonus;

                setCell(row, D_COL_SIGN, "", dataStyle);  // 签名列留空
            }

            // 合计行：前9列空，备注列写"合计："，业绩点、科研奖金填汇总值，签名列无内容
            Row totalRow = sheet.createRow(rowIdx);
            totalRow.setHeightInPoints(18);
            for (int i = 0; i < D_COL_REMARK; i++) {
                setCell(totalRow, i, "", totalStyle);
            }
            setCell(totalRow,    D_COL_REMARK, "合计： ",  totalStyle);
            setCellNum(totalRow, D_COL_POINT,
                    BigDecimal.valueOf(totalPoint).stripTrailingZeros().doubleValue(), totalStyle);
            setCellNum(totalRow, D_COL_BONUS,
                    BigDecimal.valueOf(totalBonus).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue(), totalStyle);
            // 签名列不写内容

            wb.write(out);
            out.flush();

        } catch (IOException e) {
            log.error("导出明细表失败, year={}", year, e);
            throw new RuntimeException("导出明细表失败", e);
        }
    }

    // =========================================================================
    // 汇总统计表导出
    // 对应模板：安阳师范学院{year}年度科研业绩点和学术成果奖励统计表.xlsx
    //
    // 结构：
    //   第1行：合并标题（跨7列）
    //   第2行：填表人签字（0-2列） | 公示时间（3-6列）
    //   第3行：列头 部门/工号/姓名/业绩点/科研奖金(万)/备注/签名
    //   数据行：每条 SciSum 一行，签名列留空
    //   末尾行：合计行
    // =========================================================================

    private static final int C_COL_DEPT   = 0;  // 部门
    private static final int C_COL_NO     = 1;  // 工号
    private static final int C_COL_NAME   = 2;  // 姓名
    private static final int C_COL_POINT  = 3;  // 业绩点
    private static final int C_COL_BONUS  = 4;  // 科研奖金(万)
    private static final int C_COL_REMARK = 5;  // 备注
    private static final int C_COL_SIGN   = 6;  // 签名
    private static final int C_TOTAL_COLS = 7;

    /**
     * 导出科研业绩汇总统计表
     *
     * @param response HttpServletResponse
     * @param year     年度，如 "2020"
     */
    public void exportCensus(HttpServletResponse response, String year) {
        List<SciSum> list = this.baseMapper.selectCensusByYear(year);
        setResponseHeader(response, year + "年度科研业绩点和学术成果奖励统计表.xlsx");

        try (XSSFWorkbook wb = new XSSFWorkbook();
             OutputStream out = response.getOutputStream()) {

            Sheet sheet = wb.createSheet(year + "年度统计");

            // 列宽
            sheet.setColumnWidth(C_COL_DEPT,   18 * 256);
            sheet.setColumnWidth(C_COL_NO,      9 * 256);
            sheet.setColumnWidth(C_COL_NAME,   10 * 256);
            sheet.setColumnWidth(C_COL_POINT,  10 * 256);
            sheet.setColumnWidth(C_COL_BONUS,  14 * 256);
            sheet.setColumnWidth(C_COL_REMARK, 20 * 256);
            sheet.setColumnWidth(C_COL_SIGN,   14 * 256);

            CellStyle titleStyle = buildTitleStyle(wb);
            CellStyle signStyle  = buildSignStyle(wb);
            CellStyle headStyle  = buildHeadStyle(wb);
            CellStyle dataStyle  = buildDataStyle(wb);
            CellStyle totalStyle = buildTotalStyle(wb);

            int rowIdx = 0;

            // 第1行：合并标题
            Row titleRow = sheet.createRow(rowIdx++);
            titleRow.setHeightInPoints(28);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("安阳师范学院" + year + "年度科研业绩点和学术成果奖励统计表");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, C_TOTAL_COLS - 1));

            // 第2行：填表人签字（0-2） + 公示时间（3-6）
            Row signRow = sheet.createRow(rowIdx++);
            signRow.setHeightInPoints(20);
            Cell signCell = signRow.createCell(0);
            signCell.setCellValue("填表人签字： ");
            signCell.setCellStyle(signStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 2));
            Cell pubCell = signRow.createCell(3);
            pubCell.setCellValue("公示时间：");
            pubCell.setCellStyle(signStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 3, C_TOTAL_COLS - 1));

            // 第3行：列头
            Row headRow = sheet.createRow(rowIdx++);
            headRow.setHeightInPoints(18);
            String[] headers = {"部门", "工号", "姓名", "业绩点", "科研奖金(万)", "备注", "签名"};
            for (int i = 0; i < headers.length; i++) {
                Cell c = headRow.createCell(i);
                c.setCellValue(headers[i]);
                c.setCellStyle(headStyle);
            }

            // 数据行
            double totalPoint = 0;
            double totalBonus = 0;

            for (SciSum sci : list) {
                Row row = sheet.createRow(rowIdx++);
                row.setHeightInPoints(16);

                setCell(row, C_COL_DEPT,   sci.getDepartment(), dataStyle);
                setCell(row, C_COL_NO,     sci.getUsername(),   dataStyle);
                setCell(row, C_COL_NAME,   sci.getNickname(),   dataStyle);

                double point = parseDouble(sci.getPoint());
                setCellNum(row, C_COL_POINT, point, dataStyle);
                totalPoint += point;

                double bonus = sci.getBonus() == null ? 0d : sci.getBonus();
                setCellNum(row, C_COL_BONUS, bonus, dataStyle);
                totalBonus += bonus;

                setCell(row, C_COL_REMARK, "", dataStyle);
                setCell(row, C_COL_SIGN,   "",              dataStyle);  // 签名列留空
            }

            // 合计行
            Row totalRow = sheet.createRow(rowIdx);
            totalRow.setHeightInPoints(18);
            setCell(totalRow,    C_COL_DEPT,   "",       totalStyle);
            setCell(totalRow,    C_COL_NO,     "",       totalStyle);
            setCell(totalRow,    C_COL_NAME,   "合计：", totalStyle);
            setCellNum(totalRow, C_COL_POINT,
                    BigDecimal.valueOf(totalPoint).stripTrailingZeros().doubleValue(), totalStyle);
            setCellNum(totalRow, C_COL_BONUS,
                    BigDecimal.valueOf(totalBonus).setScale(4, BigDecimal.ROUND_HALF_UP).doubleValue(), totalStyle);
            setCell(totalRow,    C_COL_REMARK, "", totalStyle);
            setCell(totalRow,    C_COL_SIGN,   "", totalStyle);

            wb.write(out);
            out.flush();

        } catch (IOException e) {
            log.error("导出统计表失败, year={}", year, e);
            throw new RuntimeException("导出统计表失败", e);
        }
    }

    // =========================================================================
    // 私有工具方法
    // =========================================================================

    private void setResponseHeader(HttpServletResponse response, String rawFileName) {
        String fileName = URLEncoder.encode(rawFileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + fileName);
    }

    private void setCell(Row row, int col, String value, CellStyle style) {
        Cell c = row.createCell(col);
        c.setCellValue(value == null ? "" : value);
        c.setCellStyle(style);
    }

    private void setCellNum(Row row, int col, double value, CellStyle style) {
        Cell c = row.createCell(col);
        c.setCellValue(value);
        c.setCellStyle(style);
    }

    private double parseDouble(String s) {
        if (s == null || s.isBlank()) return 0;
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // =========================================================================
    // 样式工厂（每个 Workbook 独立创建，不可跨 wb 共用）
    // =========================================================================

    /** 标题行：居中、加粗、16号字 */
    private CellStyle buildTitleStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        Font font = wb.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 16);
        style.setFont(font);
        return style;
    }

    /** 填表人签字行：左对齐 */
    private CellStyle buildSignStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        Font font = wb.createFont();
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);
        return style;
    }

    /** 列头：居中、加粗、有边框、浅灰背景 */
    private CellStyle buildHeadStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        setBorder(style, BorderStyle.THIN);
        Font font = wb.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);
        return style;
    }

    /** 数据行：居中、有边框、自动换行 */
    private CellStyle buildDataStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);
        setBorder(style, BorderStyle.THIN);
        Font font = wb.createFont();
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);
        return style;
    }

    /** 合计行：居中、加粗、有边框 */
    private CellStyle buildTotalStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        setBorder(style, BorderStyle.THIN);
        Font font = wb.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);
        return style;
    }

    private void setBorder(CellStyle style, BorderStyle bs) {
        style.setBorderTop(bs);
        style.setBorderBottom(bs);
        style.setBorderLeft(bs);
        style.setBorderRight(bs);
    }
}