package popup_programs;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
/* program for javascript pop up(confirmation) */
public class p1 {

	public static void main(String[] args) throws InterruptedException  {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();		
		/*defines an implicitly wait of 30 sec*/
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies username and enters the data */
		driver.findElement(By.name("username")).sendKeys("admin");
		/* identifies password and enters the data */
		driver.findElement(By.name("pwd")).sendKeys("manager");
		/* identifies login button and clicks */
		driver.findElement(By.id("loginButton")).click();
		/* identifies users button and clicks */
		driver.findElement(By.xpath("//a[@class='content users']")).click();
		/* identifies new user button and clicks */
		driver.findElement(By.xpath("//div[text()='New User']")).click();
		
		/* pauses the program for 2 sec*/
		Thread.sleep(2000);
		
		/* identifies firstname and enters the data */
		driver.findElement(By.
				xpath("(//input[@name='firstName'])[2]")).sendKeys("abhi");
		/* identifies close button and clicks */
		driver.findElement(By.
				xpath("//div[contains(@class,'closeButton hide')]")).click();
		/* creates an Object of WebDriverWait*/
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		/* waits until the pop up is loaded*/
		wait.until(ExpectedConditions.alertIsPresent());
		
		/* switches the control to the pop up */
		Alert a = driver.switchTo().alert();
		/* retrieves the text from the pop up*/
		String text = a.getText();
		System.out.println(text);
		
		/* clicks on Ok button */
		//a.accept();
		
		/* clicks on cancel button */
		a.dismiss();
	
	}
}
