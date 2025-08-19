

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Module4_Assignment1 {
	
	static WebDriver driver;
	static List<String> userIDList = new ArrayList<>();
	static List<String> passwordList = new ArrayList<>();
	
	public static void main(String[] args) throws IOException {
		/*
		 Assignment -1(Apache POI (Data Driven)):
		➤ url : http://demo.guru99.com/V4/
		➤ Get the data from excel sheet using Apache poi
		➤ Enter the username 
		➤ Enter the password
		➤ Click on Login button
		➤ One prompt will open click on OK 
		 */
		
		Selenium_Module4_Assignment1.getUserData();
		executeTest(); //without class object also we can call as the methods are static
	
	}
	
	
	public static void Login(String uid, String pwd)
	{
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/index.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement userID = driver.findElement(By.name("uid"));
		WebElement password = driver.findElement(By.name("password"));
		WebElement login = driver.findElement(By.name("btnLogin"));
		
		userID.sendKeys(uid);
		password.sendKeys(pwd);
		login.click();
		
		try 
		{
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert text: " + alert.getText());
            alert.accept();
        } 
		catch (org.openqa.selenium.NoAlertPresentException e) 
		{
            System.out.println("No alert present – login likely succeeded.");
        }
		
		driver.quit();
		
	}
	
	public static void executeTest()
	{
		for(int i=0; i<userIDList.size(); i++)
		{
			Login(userIDList.get(i), passwordList.get(i));
		}
	}
	
	
	public static void getUserData() throws IOException
	{
		FileInputStream file = new FileInputStream("C:\\Users\\Hp\\Downloads\\TestData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int rowCount = sheet.getLastRowNum();
		System.out.println("Row Count: " + rowCount);
		
		int colCount = sheet.getRow(0).getLastCellNum();
		System.out.println("Column Count: " + colCount);
		
		
		for(int i=1; i<=rowCount; i++)
		{
			XSSFRow currentRow = sheet.getRow(i);
				
					String userid = currentRow.getCell(0).toString();
					userIDList.add(userid);
				
					String paswd = currentRow.getCell(1).toString();
					passwordList.add(paswd);
			
		}
		
		System.out.println("UserID: " + userIDList);
		System.out.println("Password: " + passwordList);
		
		workbook.close();
		file.close();
	}
	
	
	
}
