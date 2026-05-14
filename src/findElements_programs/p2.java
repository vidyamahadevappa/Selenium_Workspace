package findElements_programs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for findelements() */
public class p2 {
	public static void main(String[] args)  {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.facebook.com/");
		/* identifies all the matching webelements with the xpath=//a */
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		/* returns the size of the list */
		System.out.println(links.size());
		/* returns the type of the list */
		System.out.println(links.getClass().getName());
		
		/*retrieves the text of all the links*/
		for(WebElement lv:links)
		{
			String text = lv.getText();
			System.out.println(text);
		}
		
	}
}
