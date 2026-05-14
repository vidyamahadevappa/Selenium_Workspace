package screenshot_programs;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for screenshot */
public class p1 {

	public static void main(String[] args) throws IOException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.facebook.com");
		/* converts the object from WebDriver type to TakesScreenshot type */
		TakesScreenshot t = (TakesScreenshot) driver;
		/*
		 * captures the screenshot and returns it in the form of 
		 * java File class Object
		 */
		File src = t.getScreenshotAs(OutputType.FILE);
		/*
		 * creates the Object Java File class which will point 
		 * towards the physical file
		 */
		File dest = new File("./screenshot/p1.png");
        /* copies the content from src to dest */
		FileUtils.copyFile(src, dest);

	}
}
