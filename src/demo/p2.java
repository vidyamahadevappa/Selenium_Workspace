package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class p2 {
	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver", 
				   "./drivers/geckodriver.exe");

		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.facebook.com");
	}
}
