

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Selenium_Module3_Assignment1 {
	
		/*
		 Assignment -1(TestNG):
		➤ url : https://demo.guru99.com/test/login.html
		➤ Using TestNG Annotaions to complete this assignment
		➤ In Before test annotation must have the initialize the drivers
		➤ In Test annotation we have to enter the username and password
		➤ You need to take the data(username and password) from datadriven method using @DataProvider annotation
		➤ In After annotation must have the close() to close the application
		 */
		
		WebDriver driver;
	
		@BeforeTest
		public void setUp()
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}
		
		
		@Test(dataProvider = "loginData")
		public void loginTest(String email, String password)
		{
			driver.get("https://demo.guru99.com/test/login.html");
			
			WebElement emailField = driver.findElement(By.id("email"));
			WebElement passwordField = driver.findElement(By.id("passwd"));
			WebElement signInBtn = driver.findElement(By.id("SubmitLogin"));
			
			emailField.sendKeys(email);
			passwordField.sendKeys(password);
			signInBtn.click();
		}
		
		
		@DataProvider(name = "loginData")
		public Object[][] getData()
		{
			return new Object[][]
			{
				{"testuser1@gmail.com", "password1"},
				{"testuser2@gmail.com", "password2"}
			};
		}
		
		
	
		@AfterTest
		public void tearDown()
		{
			driver.quit();
		}
}
