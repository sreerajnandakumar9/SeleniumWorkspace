package selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		Object[][] dynamicdata = {

				{ "SNO", "FRUIT", "COUNT", "IsLimited" }, { 1, "Guava", 5, true }, { 2, "Mango", 20, false },
				{ 2, "Grape", 15, false },

		};
		int rows = dynamicdata.length;
		int cols = dynamicdata[0].length;

		System.out.println(rows);
		System.out.println(cols);
		XSSFCellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		

		for (int r = 0; r < rows; r++) {

			XSSFRow row = sheet.createRow(r);
			for (int c = 0; c < cols; c++) {

				XSSFCell cell = row.createCell(c);
				Object value = dynamicdata[r][c];
				if (value instanceof String)
					cell.setCellValue((String) value);

				if (value instanceof Boolean)
					cell.setCellValue((Boolean) value);

				if (value instanceof Integer)
					cell.setCellValue((Integer) value);

				if (r == 0) {
					cell.setCellStyle(headerStyle);
				}

			}

		}
		for (int c = 0; c < cols; c++) {
			sheet.autoSizeColumn(c);
		}
		try {

			String FilePath = "C://Users//SREE//Downloads//test.xlsx";
			FileOutputStream fip = new FileOutputStream(FilePath);
			workbook.write(fip);
			fip.close();
			System.out.println("Data has been written to Excel successfully");
		} catch (IOException E) {
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String newFilePath = "C://Users//SREE//Downloads//test_" + timestamp + ".xlsx";

			FileOutputStream fos = new FileOutputStream(newFilePath);
			workbook.write(fos);
			fos.close();
			workbook.close();

			System.out.println("⚠️ Original file in use, wrote to new file: " + newFilePath);

		}

	}
}
