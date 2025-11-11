package testScript;

import java.io.IOException;

import org.testng.annotations.Test;

import base.TestNGBase;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends TestNGBase {
	
	@Test(priority = 1,description = "Verifying the login credentials with valid username and password")
	public void verifyLoginWithValidCredentials() throws IOException 
	{
		String usernameValue=ExcelUtility.getStringData(1, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername(usernameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.enterSubmit();
	/*	WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click(); */
	}
	@Test(priority = 2,description = "Verifying the login credentials with invalid username and valid password")
	public void verifyLoginWithInvalidUsernameValidPassword() throws IOException {
		
		String usernameValue=ExcelUtility.getStringData(2, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(2, 1, "LoginSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername(usernameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.enterSubmit();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();*/
	}
	@Test(priority = 3,description = "Verifying the login credentials with valid username and invalid password")
	public void verifyLoginWithValidUsernameInvalidPassword() throws IOException {
		String usernameValue=ExcelUtility.getStringData(3, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(3, 1, "LoginSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername(usernameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.enterSubmit();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();*/
	}

	@Test(priority = 4,description = "Verifying the login credentials with invalid username and password")
	public void verifyLoginWithInvalidUsernameInvalidPassword() throws IOException {
		
		String usernameValue=ExcelUtility.getStringData(4, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(4, 1, "LoginSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername(usernameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.enterSubmit();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();*/
	}
}
