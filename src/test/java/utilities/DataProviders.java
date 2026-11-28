package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//data provider 1
	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException

	{
		String path = "H:\\Selenium Webdriver\\tutorialsninja0.1\\testData\\TutorialNinjaDemo_TestData.xlsx";
		ExcelUtility xlutil = new ExcelUtility(path);

		int totalrows = xlutil.getRowCount("sheet1");
		int totalcols = xlutil.getCellCount("Sheet1", 1);

		String logindata[][] = new String[totalrows][totalcols];

		for (int i = 1; i <= totalrows; i++) {
			for (int j = 0; j < totalcols; j++) {
				logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
			}
		}
		return logindata;
	}
	
	//data provider 2
	
	//data provider 3
}
