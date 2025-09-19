package selenium;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Coookies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Set<Cookie> ck = driver.manage().getCookies();
	//	System.out.println(ck);
		//System.out.println(ck.size());
		
		for(Cookie e:ck) {
			//System.out.println(e.getName()+" : "+e.getValue());
            Cookie name =driver.manage().getCookieNamed("NID");
           //System.out.println(name);
		}
		
		Cookie cookie1 = new Cookie("TestCookie","cookie1");
		driver.manage().addCookie(cookie1);
		Set<Cookie> cookies =driver.manage().getCookies();
        System.out.println(cookies.size());

		for(Cookie e:cookies) {
			System.out.println(e.getName()+" : "+e.getValue());
		}
		System.out.println("Delete cookie1............");

		for(Cookie e:cookies) {
			System.out.println(e.getName()+" : "+e.getValue());
		}
		driver.quit();

	}

}
