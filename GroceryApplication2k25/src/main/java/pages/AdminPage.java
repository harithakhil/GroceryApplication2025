package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AdminPage {
	
	public WebDriver driver;
	public AdminPage(WebDriver driver) {
		
		this.driver=driver;
		
	}
	public void clickMoreInfo() {
		WebElement adminUserTile=driver.findElement(By.xpath("//a[@class='small-box-footer']"));
		adminUserTile.click();
	}
	public void clickNew() {
		WebElement clickNew=driver.findElement(By.xpath("//i[@class='fas fa-edit']"));
		clickNew.click();
	}
	public void enterAdminUsername() {
		WebElement enterUsername=driver.findElement(By.xpath("//input[@id='username']"));
		enterUsername.sendKeys("admin391");
	}
	public void enterAdminPassword() {
		WebElement enterPassword=driver.findElement(By.xpath("//input[@id='password']"));
		enterPassword.sendKeys("password901");
	}
	public void selectUserType() {
		WebElement selectUserType=driver.findElement(By.xpath("//select[@id='user_type']"));
		selectUserType.click();
		Select type=new Select(selectUserType);
		type.selectByIndex(1);
	}
	public void clickSave() {
		WebElement clickSave=driver.findElement(By.xpath("//button[@class='btn btn-block-sm btn-danger' and @name='Create']"));
		clickSave.click();
	}
	public void isAlertDisplayed() {}
}
