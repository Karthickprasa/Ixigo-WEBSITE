package Config;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;

import org.apache.poi.ss.usermodel.Cell;

import org.apache.poi.ss.usermodel.Row;

import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	private static final String FILE_PATH = "C:\\Users\\kthopper\\eclipse-workspace\\IXIGO\\src\\test\\java\\Resources\\Data.xlsx\"";

	public static Object[][] fetchingDataFromExcellSheet() throws IOException {

		FileInputStream file = new FileInputStream(FILE_PATH);

		Workbook workbook = new XSSFWorkbook(file);

		Sheet sheet = workbook.getSheetAt(0);

		int rowCount = sheet.getPhysicalNumberOfRows();

		int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

		Object[][] testData = new String[rowCount][colCount];

		for (int i = 0; i < rowCount; i++) {

			Row row = sheet.getRow(i);

			for (int j = 0; j < colCount; j++) {

				Cell cell = row.getCell(j);

				if (cell != null) {

					testData[i][j] = cell.toString();

				} else {

					testData[i][j] = "";

				}

			}

		}

		workbook.close();

		file.close();

		System.out.println(testData);

		return testData;

	}

}
