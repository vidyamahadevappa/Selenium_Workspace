package webdriver_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*program for get() and close()*/

public class p1 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", 
				"./drivers/chromedriver.exe");
		
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.naukri.com");
		
		/* closes the browser */
		driver.close();
	}

}
