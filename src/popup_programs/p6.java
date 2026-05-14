package popup_programs;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for file upload pop up */
public class p6 {

	public static void main(String[] args) throws InterruptedException, AWTException {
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

		Thread.sleep(2000);

		fileUpload("D:\\Selenium_Workspace\\selenium_project\\upload\\AbhiResume.docx");
		
	}

	public static void fileUpload(String location) throws AWTException
	{
		/* writes the content into the clipboard */
		StringSelection s = new StringSelection(location);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
        /* creates an Object of Robot class */
		Robot r = new Robot();
        /* presses control+v */
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		/* releases control+v */
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
        /* presses and releases Enter */
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}
}
