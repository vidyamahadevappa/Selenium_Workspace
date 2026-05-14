package autosuggestion_programs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program to click on selenium webdriver in the autosuggestion */
public class p2 {

	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.google.co.in/");
		/* identifies the search box and enters the data selenium*/
		driver.findElement(By.id("APjFq")).sendKeys("selenium");
		/* pauses the program for 1 sec*/
		Thread.sleep(1000);
		/* identifies all the autosuggestions */
		List<WebElement> autoSuggestions = driver.findElements
				(By.xpath("//span[contains(text(),'selenium')]"));
	    /* retrieves  the text from all the autosuggestions */
		for(WebElement lv:autoSuggestions)
		{
			String text = lv.getText();
			/* clicks on selenium webdriver */
			if(text.equals("selenium webdriver"))
			{
				lv.click();
				break;
			}
		}
	
	}
}
