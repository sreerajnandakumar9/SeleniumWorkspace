package selenium;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelectProduct {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		Thread.sleep(4000);
		WebElement inputField = driver
				.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", inputField);
		Thread.sleep(4000);

		WebElement search = driver
				.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		search.sendKeys("Redmi");
		search.sendKeys(Keys.ENTER);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));

		List<WebElement> ele = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(" //div[@class='KzDlHZ']")));
		List<WebElement> products = driver.findElements(By.xpath(" //div[@class='KzDlHZ']"));

		for (WebElement txt : products) {

			String productText = txt.getText();

			if (productText.contains("REDMI A3X (Midnight Black, 64 GB)")) {
				// js.executeScript("window.scrollBy(0,1000)");
				System.out.println(productText);

				Thread.sleep(4000);

				txt.click();
				 switchToWindow() ;
				  System.out.println(driver.getTitle());

				break;
			}
			
			//Thread.sleep(4000);
			// driver.switchTo().window(ParentWindow);

		}
		

		driver.quit();

	}
	public static void switchToWindow() throws InterruptedException {
		
		String ParentWindow = driver.getWindowHandle();

		Set<String> windows = driver.getWindowHandles();

		for (String getWindows : windows) {

			if (getWindows != ParentWindow) {

				driver.switchTo().window(getWindows);
				Thread.sleep(7000);

			}
		}
	}
}


