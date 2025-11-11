package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class NewsPage {

	public WebDriver driver;
	public NewsPage(WebDriver driver) {
		
		this.driver=driver;
		
	}
	public void manageNewsIcon() {
		WebElement manageNewsIcon=driver.findElement(By.xpath("//p[text()='Manage News']"));
		manageNewsIcon.click();
	}
	public void newIcon() {
		WebElement newIcon=driver.findElement(By.xpath("//a[@class='btn btn-rounded btn-danger']"));
		newIcon.click();
	}
	public void enterTextArea() {
		WebElement textArea=driver.findElement(By.xpath("//textarea[@id='news']"));
		textArea.sendKeys("Latest Updates");
	}
	public void enterSubmitBtn() {
		WebElement submitBtn=driver.findElement(By.xpath("//button[@type='submit']"));
		submitBtn.click();
	}
	public void clickSearch() {
		WebElement clickSearch=driver.findElement(By.xpath("//a[@class='btn btn-rounded btn-primary']"));
		clickSearch.click();
	}
	public void enterText() {
		
		WebElement enterText=driver.findElement(By.xpath("//input[@class='form-control']"));
		enterText.sendKeys("Latest Updates");
	} 
	public void clickSearchSubmit() {
		WebElement searchSubmit=driver.findElement(By.xpath("//button[@class='btn btn-danger btn-fix']"));
		searchSubmit.click();
	}
	public void clickReset() {
		WebElement resetBtn=driver.findElement(By.xpath("//a[@class='btn btn-default btn-fix']"));
		resetBtn.click();
	}
	public void returnHomePage() {
		WebElement clickHome=driver.findElement(By.xpath("//a[text()='Home']"));
		clickHome.click();
	}
	public boolean isDisplayed() {
		WebElement alert=driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
		return alert.isDisplayed();
	}
}
