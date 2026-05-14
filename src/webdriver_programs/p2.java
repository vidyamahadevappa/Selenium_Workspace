package webdriver_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*program for getTitle() , getCurrentUrl() and getPageSource()*/
public class p2 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", 
				"./drivers/chromedriver.exe");

		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();

		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.facebook.com");

		/* retrieves the title of the webpage */
		String loginPageTitle = driver.getTitle();
		System.out.println(loginPageTitle);

		/* retrieves the URL of the webpage */
		String loginPageUrl = driver.getCurrentUrl();
		System.out.println(loginPageUrl);
		
		String PS = driver.getPageSource();
		System.out.println(PS);
	}
}
