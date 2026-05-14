package popup_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/* program for geolocation and notifications pop up*/

public class p10 {
	
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
        /* creates the Object of ChromeOptions */
		ChromeOptions options = new ChromeOptions();
		/* disables notifications */
		options.addArguments("--disable-notifications");
		/* disables geolocation */
		options.addArguments("--disable-geolocation");

		/* opens chrome browser */
		WebDriver driver = new ChromeDriver(options);
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.hdfc.com");

	}
}
