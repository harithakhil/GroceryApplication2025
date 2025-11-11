package testScript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.TestNGBase;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends TestNGBase{
	
	@Test (priority = 1,description = "Verifying the login credentials with valid username and password")
	public void verifyLoginAndLogout() throws IOException 
	{
		String usernameValue=ExcelUtility.getStringData(1, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername(usernameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.enterSubmit();
		HomePage homePage=new HomePage(driver);
		homePage.adminIcon();
		homePage.logOut();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		WebElement adminIcon=driver.findElement(By.xpath("//a[@data-toggle='dropdown']"));
		adminIcon.click();
		WebElement logout=driver.findElement(By.xpath("//i[@class='ace-icon fa fa-power-off']"));
		logout.click();*/
	}

}
