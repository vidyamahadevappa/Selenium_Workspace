package popup_programs;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for file upload pop up (Auto It)*/
public class p8 {

	public static void main(String[] args) throws InterruptedException, AWTException, IOException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=23531&wExp=N&utm_source=google&utm_medium=cpc&utm_campaign=Brand&gad=1&gclid=EAIaIQobChMI1_OZnqDn_gIVBR4rCh0KlACNEAAYASAAEgJdZ_D_BwE&gclsrc=aw.ds");
		/* identifies and clicks on upload resume button */
		driver.findElement(By.xpath("//button[text()='Upload Resume']")).click();
		/* pause the program for 2 sec*/
		Thread.sleep(2000);
		/* executes the exe file */
		Runtime.getRuntime().exec("./upload/fileupload.exe");
	}
}
