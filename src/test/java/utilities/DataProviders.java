package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException {
		String path = ".\\testData\\opencart_test_data.xlsx";
		ExcelUtilities utility = new ExcelUtilities(path);
		
		int totalRows = utility.getRowCount("Sheet1");
		int totalColumns = utility.getColumnCount("Sheet1",1);
		
		String loginData[][] = new String[totalRows][totalColumns];
		
		for(int r=1; r<=totalRows; r++) {
			for(int c=0; c<totalColumns; c++) {
				loginData[r-1][c] = utility.getCellValue("Sheet1", r, c);
			}
		}
		return loginData;
	}

}
