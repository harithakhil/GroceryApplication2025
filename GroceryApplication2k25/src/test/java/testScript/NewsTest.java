package testScript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestNGBase;
import pages.LoginPage;
import pages.NewsPage;
import utilities.ExcelUtility;

public class NewsTest extends TestNGBase {
	
	@Test
	public void verifyAddNews() throws IOException {
		
		String usernameValue=ExcelUtility.getStringData(1, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.enterSubmit();
		NewsPage newsPage=new NewsPage(driver);
		newsPage.manageNewsIcon();
		newsPage.newIcon();
		newsPage.enterTextArea();
		newsPage.enterSubmitBtn();
		boolean isDisplayed=newsPage.isDisplayed();
		Assert.assertTrue(isDisplayed);
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		WebElement manageNewsIcon=driver.findElement(By.xpath("//p[text()='Manage News']"));
		manageNewsIcon.click();
		WebElement newIcon=driver.findElement(By.xpath("//a[@class='btn btn-rounded btn-danger']"));
		newIcon.click();
		WebElement textArea=driver.findElement(By.xpath("//textarea[@id='news']"));
		textArea.sendKeys("Latest Updates");
		WebElement submitBtn=driver.findElement(By.xpath("//button[@type='submit']"));
		submitBtn.click();*/
		
		
	}
	
	@Test
	public void verifySearchNews() throws IOException {
		
		String usernameValue=ExcelUtility.getStringData(1, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.enterSubmit();
		NewsPage newPage=new NewsPage(driver);
		newPage.manageNewsIcon();
		newPage.clickSearch();
		newPage.enterText();
		newPage.clickSearch();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		WebElement manageNewsIcon=driver.findElement(By.xpath("//p[text()='Manage News']"));
		manageNewsIcon.click();
		WebElement clickSearch=driver.findElement(By.xpath("//a[@class='btn btn-rounded btn-primary']"));
		clickSearch.click();
		WebElement enterText=driver.findElement(By.xpath("//input[@class='form-control']"));
		enterText.sendKeys("Latest Updates");
		WebElement searchSubmit=driver.findElement(By.xpath("//button[@class='btn btn-danger btn-fix']"));
		searchSubmit.click();*/
	}
	
	@Test
	public void verifyResetandHome() throws IOException 
	
	{
		String usernameValue=ExcelUtility.getStringData(1, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.enterSubmit();
		NewsPage newPage=new NewsPage(driver);
		newPage.manageNewsIcon();
		newPage.clickSearch();
		newPage.enterText();
		newPage.clickSearch();
		newPage.clickReset();
		newPage.returnHomePage();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		WebElement manageNewsIcon=driver.findElement(By.xpath("//p[text()='Manage News']"));
		manageNewsIcon.click();
		WebElement clickSearch=driver.findElement(By.xpath("//a[@class='btn btn-rounded btn-primary']"));
		clickSearch.click();
		WebElement enterText=driver.findElement(By.xpath("//input[@class='form-control']"));
		enterText.sendKeys("Latest Updates");
		WebElement searchSubmit=driver.findElement(By.xpath("//button[@class='btn btn-danger btn-fix']"));
		searchSubmit.click();
		WebElement resetBtn=driver.findElement(By.xpath("//a[@class='btn btn-default btn-fix']"));
		resetBtn.click();
		WebElement clickHome=driver.findElement(By.xpath("//a[text()='Home']"));
		clickHome.click();*/
		
	}

}
