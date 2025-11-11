package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestNGBase {
	
public WebDriver driver; //its an interface
	
	@BeforeMethod
	
	public void initializeBrowser() {
		driver= new ChromeDriver(); //chromedriver is a class which implements web browser
		/*ChromeOptions options = new ChromeOptions();
		Map<String,Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);
		driver=new ChromeDriver(options);*/
		driver.get("https://groceryapp.uniqassosiates.com/admin/login"); //open url
		driver.manage().window().maximize();
		//driver.manage().window().minimize();
				
	}
	@AfterMethod
	public void closeBrowser() {
		//driver.close();
		//System.out.println("closed");
		//driver.quit();
	}

}
