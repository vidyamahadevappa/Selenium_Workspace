package apache_programs;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p6 {
	public static void main(String[] args) throws Throwable {
		FileInputStream f = new FileInputStream("./data/demo.properties");
		Properties p = new Properties();
		p.load(f);

		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get(p.getProperty("url"));
		/* identifies username and enters the data */
		driver.findElement(By.name("username")).sendKeys(p.getProperty("username"));
		/* identifies password and enters the data */
		driver.findElement(By.name("pwd")).sendKeys(p.getProperty("password"));
		/* identifies login button and clicks */
		driver.findElement(By.id("loginButton")).click();

	}
}
