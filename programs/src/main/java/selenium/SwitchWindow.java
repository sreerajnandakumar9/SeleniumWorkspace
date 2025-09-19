package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SwitchWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ELE = driver.findElement(By.xpath("//button[normalize-space()='New Tab']"));
		js.executeScript("arguments[0].scrollIntoView(true);", ELE);
		ELE.click();
		String ParentWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for (String windowhandles : windows) {
			if (windowhandles != ParentWindow) {

				driver.switchTo().window(windowhandles);

			}

		}
		String title = driver.getTitle();
		Assert.assertEquals("SDET-QA Blog", title, "Chck Titles");
		System.out.println("Title Matched");
		driver.switchTo().window(ParentWindow);
		System.out.println(driver.getCurrentUrl());
		driver.quit();

	}

}
