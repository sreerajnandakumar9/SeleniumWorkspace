package selenium;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleLocation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Map<String,Object> prefs = new HashMap<>();
		// 1=Allow, 2=Block, 0=Default
		 prefs.put("profile.default_content_setting_values.geoLocation", 1);
		 ChromeOptions opt = new ChromeOptions();
		 opt.setExperimentalOption("prefs", prefs);
		 
		 WebDriver driver = new ChromeDriver(opt);
			driver.manage().window().maximize();
			driver.get("https://whatmylocation.com/");
		    System.out.println(driver.getTitle());
			driver.quit();

	}

}
