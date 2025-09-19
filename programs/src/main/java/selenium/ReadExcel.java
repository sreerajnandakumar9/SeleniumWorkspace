package selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		String FilePath = "C://Users//SREE//Downloads//download.xlsx";
		FileInputStream fip = new FileInputStream(FilePath);

		XSSFWorkbook workbook = new XSSFWorkbook(fip);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int row = sheet.getLastRowNum();
		int cols = sheet.getRow(1).getLastCellNum();

		System.out.println("Rows - " + row);
		System.out.println("Columns - " + cols);

		for (int r = 0; r <=row; r++) {

			XSSFRow rows = sheet.getRow(r);
			for (int j = 0; j < cols; j++) {

				XSSFCell cell = rows.getCell(j);
				//System.out.println();
//				switch(cell.getCellType()) {
//				
//				case STRING:System.out.println(cell.getStringCellValue());
//				break;
//				case NUMERIC:System.out.println(cell.getNumericCellValue());
//				break;
//				case BOOLEAN:System.out.println(cell.getBooleanCellValue());
//				break;
//				}
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();

		}
		   workbook.close();
           fip.close();
	}

}
