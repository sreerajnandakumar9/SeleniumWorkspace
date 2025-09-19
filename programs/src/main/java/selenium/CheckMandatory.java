package selenium;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckMandatory {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		

	  	        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

	        // Fake user profile
	        Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        prefs.put("profile.default_content_settings.popups", 1);
	        prefs.put("profile.default_content_setting_values.popups", 1);
	        options.setExperimentalOption("prefs", prefs);
			WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		Thread.sleep(18000);
	
		
		List<WebElement> labels = driver.findElements(By.xpath("(//div[@class='form-fields'])[1]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (WebElement ele : labels) {

			String script = "return window.getComputedStyle(arguements[0],'::after').getPropertyValue('content')";

			String fields =js.executeScript(script, ele).toString();
			System.out.println(fields);
		}
		driver.quit();

	}

}
