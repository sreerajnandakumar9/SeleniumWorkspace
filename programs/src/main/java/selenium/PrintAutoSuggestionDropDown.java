package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PrintAutoSuggestionDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
// Use Chrome Dev tool and type setTimeout(function(){debugger;},6000)		
		Thread.sleep(4000);
		WebElement inputField = driver
				.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", inputField);
		// js.executeScript("arguments[0].value='Redmi';", inputField);

		// driver.findElement(By.xpath("//input[@placeholder='Search for Products,
		// Brands and More']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("Redmi");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		List<WebElement> ele = wait
			.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='YGcVZO _2VHNef']")));
	
		for (WebElement opt : ele) {

			System.out.println(opt.getText());
			Thread.sleep(4000);

			if (opt.getText().contains("redmi 14c 5g")) {
				System.out.println("Check Text " + opt.getText());
				opt.click();
				break;
			}
		}

		driver.quit();

	}

}
