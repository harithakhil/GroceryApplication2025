package testScript;

import java.io.IOException;
import org.testng.annotations.Test;
import base.TestNGBase;
import pages.AdminPage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class AdminTest extends TestNGBase{
	
	@Test
	public void verifyAdminUser() throws IOException 
	{
		String usernameValue=ExcelUtility.getStringData(1, 0, "LoginSheet");//here login sheet is the sheet name, not excel sheet name
		String passwordValue=ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.enterSubmit();
		AdminPage adminPage=new AdminPage(driver);
		adminPage.clickMoreInfo();
		adminPage.clickNew();
		adminPage.enterAdminUsername();
		adminPage.enterAdminPassword();
		adminPage.selectUserType();
		adminPage.clickSave();
		/*WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys(usernameValue);
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(passwordValue);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		WebElement adminUserTile=driver.findElement(By.xpath("//a[@class='small-box-footer']"));
		adminUserTile.click();
		WebElement clickNew=driver.findElement(By.xpath("//i[@class='fas fa-edit']"));
		clickNew.click();
		WebElement enterUsername=driver.findElement(By.xpath("//input[@id='username']"));
		enterUsername.sendKeys("admin391");
		WebElement enterPassword=driver.findElement(By.xpath("//input[@id='password']"));
		enterPassword.sendKeys("password901");
		WebElement selectUserType=driver.findElement(By.xpath("//select[@id='user_type']"));
		selectUserType.click();
		Select type=new Select(selectUserType);
		type.selectByIndex(1);
		WebElement clickSave=driver.findElement(By.xpath("//button[@class='btn btn-block-sm btn-danger' and @name='Create']"));
		clickSave.click();
		*/
		
	}

}
