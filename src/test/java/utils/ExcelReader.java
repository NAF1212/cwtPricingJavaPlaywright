package utils;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

import java.io.InputStream;
import java.util.*;

public class ExcelReader {

    private static final DataFormatter formatter = new DataFormatter();

    @DataProvider(name = "PricingAutomateData")
    public static Object[][] getData() {
        List<Map<String, String>> list = readExcel("testdata/PricingAutomateData.xlsx", "Sheet1");

        Object[][] data = new Object[list.size()][1];

        for (int i = 0; i < list.size(); i++) {
            data[i][0] = list.get(i);
        }

        return data;
    }

    public static List<Map<String, String>> readExcel(String filePath, String sheetName) {

        List<Map<String, String>> dataList = new ArrayList<>();

        try (InputStream is = ExcelReader.class
                .getClassLoader()
                .getResourceAsStream(filePath)) {

            if (is == null) {
                throw new RuntimeException("❌ Excel file not found: " + filePath);
            }

            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("❌ Sheet not found: " + sheetName);
            }

            Row header = sheet.getRow(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> map = new HashMap<>();

                for (int j = 0; j < header.getLastCellNum(); j++) {

                    String key = formatter.formatCellValue(header.getCell(j)).trim();
                    String value = formatter.formatCellValue(row.getCell(j)).trim();

                    map.put(key, value);
                }

                dataList.add(map);
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Excel read failed: " + e.getMessage(), e);
        }

        return dataList;
    }
}