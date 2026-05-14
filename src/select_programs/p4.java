package select_programs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/* program for getOptions() */
public class p4 {
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/select.html");
		/* identifies the list box */
		WebElement listBox = driver.findElement(By.id("KB"));
		/* creates an Object of Select class */
		Select s = new Select(listBox);
		/* returns all the options from the list box */
		List<WebElement> allopt = s.getOptions();
		
		for(WebElement lv:allopt)
		{
			System.out.println(lv.getText());
		}
	}
}
