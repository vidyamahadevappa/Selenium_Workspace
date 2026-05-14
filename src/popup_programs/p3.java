package popup_programs;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/* program for javascript pop up(prompt) */
public class p3 {
	public static void main(String[] args)  {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();		
		/*defines an implicitly wait of 30 sec*/
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/prompt.html");
		/* identifies and clicks on try it button */
		driver.findElement(By.xpath("//button[text()='Try it']")).click();
		
		/* creates an Object of WebDriverWait*/
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		/* waits until the pop up is loaded*/
		wait.until(ExpectedConditions.alertIsPresent());
		
		/* switches the control to the pop up */
		Alert a = driver.switchTo().alert();
		/* enters the data into the textbox of the pop up*/
		a.sendKeys("Abhi");		
		/* clicks on Ok button */
		a.accept();
		
	}
}
