package webdriver_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/*program for manage()*/
public class p3 {
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", 
				"./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.facebook.com");
       
		/* maximizes the window */
		//driver.manage().window().maximize();
		
		/* fullscreens the window */
		//driver.manage().window().fullscreen();
		
		/* minimizes the window */
		driver.manage().window().minimize();
	}
}
