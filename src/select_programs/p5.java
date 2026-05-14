package select_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/* program for drop down */
public class p5 {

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
		driver.get("https://www.facebook.com/");
		/* identifies and clicks on Create new account */
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
	
	    /* handles day drop down */
		WebElement dayDropdown = driver.findElement(By.id("day"));		
		Select s1=new Select(dayDropdown);		
		s1.selectByValue("1");
		
		 /* handles month drop down */
		WebElement monthDropdown = driver.findElement(By.id("month"));		
        Select s2=new Select(monthDropdown);		
		s2.selectByValue("8");
		
		 /* handles year drop down */
		WebElement yearDropdown = driver.findElement(By.id("year"));	
        Select s3=new Select(yearDropdown);		
		s3.selectByValue("1998");
	}
}
