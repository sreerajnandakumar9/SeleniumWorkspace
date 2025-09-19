package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		
		WebElement ele = driver.findElement(By.cssSelector(".table.table-striped"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		
		List<WebElement> li = driver.findElements(By.cssSelector(".table.table-striped tr"));
		//WebElement element = driver.findElement(By.id("myButton"));

		// Get X and Y position
		Point location = ele.getLocation();
		int x = location.getX();
		int y = location.getY();

		System.out.println("Element X: " + x + " Y: " + y);

		System.out.println(li.size());
		
		for(int r=1;r<li.size();r++) {
			
			WebElement NAME = driver.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr["+r+"]//td[1]"));
		
		   // System.out.println(NAME.getText());
		    if(NAME.getText().equals("Chrome")) {
		    	
		    	String text = driver.findElement(By.xpath("//td[normalize-space()='Chrome']/following-sibling::*[contains(text(),'%')]")).getText();
		    	System.out.println(text);
		    	String value = driver.findElement(By.cssSelector("#chrome-cpu")).getText();
		    	System.out.println(value);
		    	
		    	if(value.contains(text)) {
		    		System.out.println("Verified Chrome CPU value is equal");
		    	}
		    	else {
		    		System.out.println("Value is not true");
		    	}
		    
		    }
		}
		
		
		driver.quit();

	}

}
