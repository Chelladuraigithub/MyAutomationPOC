package utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders
{
	//Data Provider Method 1
	
	@DataProvider(name="SiteData")
	public String[][] getSiteData() throws IOException
	{
		String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx"; //Taking excel file from testData
		
		File file = new File(path);
		if (!file.exists()) 
		{
			throw new FileNotFoundException("Excel file not found at: " + path);
		}
		
		ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
		
		//getRowCount() method returns the total number of data rows, not including the header.
		int totalRows = excelutil.getRowCount("Site Credentials");
		
		//getCellCount() method returns the total number of data columns in header.
		int totalCols = excelutil.getCellCount("Site Credentials",1);
		
		String siteData[][] = new String[totalRows][totalCols];
		
		for(int i=1;i<=totalRows;i++)
		{
			for(int j=0;j<totalCols;j++)
			{
				siteData[i-1][j] = excelutil.getCellValue("Site Credentials",i, j);
			}
		}
		return siteData; //Returning Two Dimensional Array
		
	}
	
	//Data Provider Method 2
	
		@DataProvider(name="UserData")
		public String[][] getUserData() throws IOException
		{
			String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestdata.xlsx"; //Taking excel file from testData

			File file = new File(path);
			if (!file.exists()) 
			{
				throw new FileNotFoundException("Excel file not found at: " + path);
			}

			ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
			
			//getRowCount() method returns the total number of data rows, not including the header.
			int totalRows = excelutil.getRowCount("User Credentials");
			
			//getCellCount() method returns the total number of data columns in header.
			int totalCols = excelutil.getCellCount("User Credentials",1);
			
			String userData[][] = new String[totalRows][totalCols];
			
			for(int i=1;i<=totalRows;i++)
			{
				for(int j=0;j<totalCols;j++)
				{
					userData[i-1][j] = excelutil.getCellValue("User Credentials",i, j);
				}
			}
			return userData; //Returning Two Dimensional Array
			
		}
		
		//Data Provider Method 3
		
		@DataProvider(name="ProductData")
		public String[][] getProductData() throws IOException
		{
			String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx"; //Taking excel file from testData
			
			File file = new File(path);
			if (!file.exists()) 
			{
				throw new FileNotFoundException("Excel file not found at: " + path);
			}
			
			ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
			
			//getRowCount() method returns the total number of data rows, not including the header.
			int totalRows = excelutil.getRowCount("Product Test Data");
			
			//getCellCount() method returns the total number of data columns in header.
			int totalCols = excelutil.getCellCount("Product Test Data", 1);
			
			String productData[][] = new String[totalRows][totalCols];
			
			for(int i=1;i<=totalRows;i++)
			{
				for(int j=0;j<totalCols;j++)
				{
					productData[i-1][j] = excelutil.getCellValue("Product Test Data",i, j);
				}
			}
			return productData; //Returning Two Dimensional Array
			
		}
		
		//Data Provider Method 4
		
			@DataProvider(name="CustomerData")
			public String[][] getCustomerData() throws IOException
			{
				String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx"; //Taking excel file from testData
				
				File file = new File(path);
				if (!file.exists()) 
				{
					throw new FileNotFoundException("Excel file not found at: " + path);
				}
				
				ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
				
				//getRowCount() method returns the total number of data rows, not including the header.
				int totalRows = excelutil.getRowCount("Customer Onboarding Test Data");
				
				//getCellCount() method returns the total number of data columns in header.
				int totalCols = excelutil.getCellCount("Customer Onboarding Test Data",1);
				
				String customerData[][] = new String[totalRows][totalCols];
				
				for(int i=1;i<=totalRows;i++)
				{
					for(int j=0;j<totalCols;j++)
					{
						customerData[i-1][j] = excelutil.getCellValue("Customer Onboarding Test Data",i, j);
					}
				}
				return customerData; //Returning Two Dimensional Array
				
			}
			
		//Data Provider Method 5
			
			@DataProvider(name="EnrollmentData")
			public String[][] getEnrollmentData() throws IOException
			{
				String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx"; //Taking excel file from testData
				
				File file = new File(path);
				if (!file.exists()) 
				{
					throw new FileNotFoundException("Excel file not found at: " + path);
				}
				
				ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
				
				//getRowCount() method returns the total number of data rows, not including the header.
				int totalRows = excelutil.getRowCount("Enrollment Test Data");
				
				//getCellCount() method returns the total number of data columns in header.
				int totalCols = excelutil.getCellCount("Enrollment Test Data",1);
				
				String enrollmentData[][] = new String[totalRows][totalCols];
				
				for(int i=1;i<=totalRows;i++)
				{
					for(int j=0;j<totalCols;j++)
					{
						enrollmentData[i-1][j] = excelutil.getCellValue("Enrollment Test Data",i, j);
					}
				}
				return enrollmentData; //Returning Two Dimensional Array
				
			}
			
			//Data Provider Method 6
			
			@DataProvider(name="ClaimData")
			public String[][] getClaimData() throws IOException
			{
				String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx"; //Taking excel file from testData
				
				File file = new File(path);
				if (!file.exists()) 
				{
					throw new FileNotFoundException("Excel file not found at: " + path);
				}
				
				ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
				
				//getRowCount() method returns the total number of data rows, not including the header.
				int totalRows = excelutil.getRowCount("Claim Test Data");
				
				//getCellCount() method returns the total number of data columns in header.
				int totalCols = excelutil.getCellCount("Claim Test Data",1);
				
				String claimData[][] = new String[totalRows][totalCols];
				
				for(int i=1;i<=totalRows;i++)
				{
					for(int j=0;j<totalCols;j++)
					{
						claimData[i-1][j] = excelutil.getCellValue("Claim Test Data",i, j);
					}
				}
				return claimData; //Returning Two Dimensional Array
				
			}
			
		//Data Provider Method 7
			
				@DataProvider(name="InvoiceData")
				public String[][] getInvoiceData() throws IOException
				{
					String path = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx"; //Taking excel file from testData
					
					File file = new File(path);
					if (!file.exists()) 
					{
						throw new FileNotFoundException("Excel file not found at: " + path);
					}
					
					ExcelUtility excelutil = new ExcelUtility(path); // Creating object for Excel Utility
					
					//getRowCount() method returns the total number of data rows, not including the header.
					int totalRows = excelutil.getRowCount("Invoice Test Data");
					
					//getCellCount() method returns the total number of data columns in header.
					int totalCols = excelutil.getCellCount("Invoice Test Data",1);
					
					String invoiceData[][] = new String[totalRows][totalCols];
					
					for(int i=1;i<=totalRows;i++)
					{
						for(int j=0;j<totalCols;j++)
						{
							invoiceData[i-1][j] = excelutil.getCellValue("Invoice Test Data",i, j);
						}
					}
					return invoiceData; //Returning Two Dimensional Array
					
				}
	
}