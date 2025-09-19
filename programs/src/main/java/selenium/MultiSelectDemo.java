package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDemo {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");


		WebElement toggle = driver.findElement(By.cssSelector("#colors"));

		// Create Select object
		Select multiSelect = new Select(toggle);

		// ✅ Check if dropdown is multi-select
		if (multiSelect.isMultiple()) {
			// Select multiple options
			multiSelect.selectByVisibleText("Blue");
			multiSelect.selectByVisibleText("Red");
			multiSelect.selectByIndex(3); // selects JavaScript

			Thread.sleep(2000);

			// Get selected options
			System.out.println("Selected options:");
			for (WebElement option : multiSelect.getAllSelectedOptions()) {
				System.out.println(option.getText());
			}

			// Get the first selected option
			// System.out.println("First selected: " +
			// multiSelect.getFirstSelectedOption().getText());

			multiSelect.deselectByVisibleText("Red");
			multiSelect.deselectByVisibleText("Blue");
			for (WebElement option : multiSelect.getAllSelectedOptions()) {
				System.out.println("Selected Options:- " + option.getText());
			}
		}

		driver.quit();
	}

}
