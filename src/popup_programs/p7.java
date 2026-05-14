package popup_programs;

import java.awt.AWTException;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for file upload pop up */
public class p7 {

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
		driver.get("https://www.foundit.in/seeker/registration?spl=IN-Acq-SEM-Google-IP_IN_SER_Monster_Brand_Exact_17052022-GSN-Monster-monsterindia-Both-Brand---637202008768---CPC-6645446156&utm_campaign=IN_Acq_SEM-Google-IP_IN_SER_Monster_Brand_Exact_17052022-GSN-Monster-monsterindia-&utm_medium=SEM&utm_source=Google-GSN-CPC&utm_term=SEM_monsterindia&gclid=EAIaIQobChMIyuLen7Ln_gIVF2Z9Ch3mFgGqEAAYASAAEgL5B_D_BwE");
		/* identifies and clicks on upload resume button */
		driver.findElement(By.xpath("//div[@class='uploadResume']")).click();
		Thread.sleep(2000);
		/* uploads the file */
		p6.fileUpload("D:\\Selenium_Workspace\\selenium_project\\upload\\AbhiResume.docx");
	}
}
