package com.hb0730.boot.admin.modules.sys.system.util;

import com.hb0730.boot.admin.base.util.PasswordUtil;
import com.hb0730.boot.admin.modules.sys.system.model.entity.SysUser;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtil {
    public static List<SysUser> readExcel(InputStream inputStream) throws IOException {
        List<SysUser> excelDataList = new ArrayList<>();

        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0); // 假设只有一个Sheet

        Iterator<Row> rowIterator = sheet.rowIterator();
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            if (row.getRowNum() == 0) {
                // 跳过表头
                continue;
            }

            SysUser excelData = new SysUser();
            XSSFCell cell1 = getOrCreateCell(row, 0); // 院系部门
            XSSFCell cell2 = getOrCreateCell(row, 1); // 工号
            XSSFCell cell3 = getOrCreateCell(row, 2); // 姓名
            XSSFCell cell4 = getOrCreateCell(row, 3); // 身份证号
            XSSFCell cell5 = getOrCreateCell(row, 4); // 性别
            XSSFCell cell6 = getOrCreateCell(row, 5); // 民族
            XSSFCell cell7 = getOrCreateCell(row, 6); // 手机号码
            XSSFCell cell8 = getOrCreateCell(row, 7); // 主修专业
            XSSFCell cell9 = getOrCreateCell(row, 8); // 职称
            XSSFCell cell10 = getOrCreateCell(row, 9); // 毕业院校
            XSSFCell cell11 = getOrCreateCell(row, 10); // 学位
            XSSFCell cell12 = getOrCreateCell(row, 11); // 邮箱

            // 设置 SysUser 对象的各个字段
            excelData.setDepartment(getCellStringValue(cell1)); // 院系部门
            excelData.setUsername(getCellStringValue(cell2));  // 工号
            excelData.setNickname(getCellStringValue(cell3));  // 姓名
            excelData.setIdnumber(getCellStringValue(cell4));  // 身份证号
            String sexValue = getCellStringValue(cell5);
            if ("男".equals(sexValue)) {
                excelData.setSex(1); // 男
            } else if ("女".equals(sexValue)) {
                excelData.setSex(0); // 女
            } else {
                excelData.setSex(1); // 如果数据不是“男”或“女”，可以设置为-1或其他默认值，表示未知
            }
            excelData.setNation(getCellStringValue(cell6));    // 民族
            excelData.setPhone(getCellStringValue(cell7));     // 手机号码
            excelData.setMajor(getCellStringValue(cell8));     // 主修专业
            excelData.setJobtitle(getCellStringValue(cell9));  // 职称
            excelData.setGraduate(getCellStringValue(cell10)); // 毕业院校
            excelData.setDegree(getCellStringValue(cell11));   // 学位
            excelData.setEmail(getCellStringValue(cell12));    // 邮箱

            // 设置密码
//            String userName = cell2.getStringCellValue();
            excelData.setPassword(PasswordUtil.encoder("123456"));
            excelData.setIsEnabled(1);
            excelDataList.add(excelData);
        }

        workbook.close();
        return excelDataList;
    }

    private static String getCellStringValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        DataFormatter dataFormatter = new DataFormatter();
        return dataFormatter.formatCellValue(cell);
    }

    private static XSSFCell getOrCreateCell(Row row, int columnIndex) {
        XSSFCell cell = (XSSFCell) row.getCell(columnIndex);
        if (cell == null) {
            cell = (XSSFCell) row.createCell(columnIndex);
            cell.setCellValue("");
        }
        return cell;
    }
}


