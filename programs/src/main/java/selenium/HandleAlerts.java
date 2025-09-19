package selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.findElement(By.cssSelector("#alertBtn")).click();
		//Wait Method
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));
		Alert alert  =wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		//Javascript method
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ELE =driver.findElement(By.cssSelector("#confirmBtn"));

		js.executeScript("arguments[0].scrollIntoView(true);", ELE);
		ELE.click();

		try {
			js.executeScript("window.alert=finction{};");
		} catch (Exception e) {
			System.out.println("Handled JS");
		}
		
		driver.quit();
	}

}
