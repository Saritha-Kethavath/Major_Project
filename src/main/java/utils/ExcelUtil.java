package utils;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtil {

    private static final String EXCEL_PATH = "C:\\Users\\2474125\\OneDrive - Cognizant\\Desktop\\TestData.xlsx";


    public static String getCellData(int sheetIndex, int rowNum, int colNum) {
        try {
            FileInputStream fis = new FileInputStream(EXCEL_PATH);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);

            XSSFSheet sheet = workbook.getSheetAt(sheetIndex);
            XSSFRow row = sheet.getRow(rowNum);
            XSSFCell cell = row.getCell(colNum);

            String value = cell.getStringCellValue();

            workbook.close();
            fis.close();

            return value;

        } catch (Exception e) {
        	e.printStackTrace();
            throw new RuntimeException("Unable to read Excel data");
        }
    }
}
