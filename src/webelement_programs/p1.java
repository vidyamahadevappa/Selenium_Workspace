package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for findElement() and locator */
public class p1 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/selenium1.html");
		
		/* identifies the webelement with id=i1 */
		//WebElement link = driver.findElement(By.id("i1"));
		
		/* identifies the webelement with name=n1 */
		//WebElement link = driver.findElement(By.name("n1"));
		
		/* identifies the webelement with class=c1 */
		//WebElement link = driver.findElement(By.className("c1"));
		
		/* identifies the webelement with tagname=a */
		//WebElement link = driver.findElement(By.tagName("a"));
		
		/* identifies the webelement with text=Facebooooook */
		//WebElement link = driver.findElement(By.linkText("Facebooooook"));
      
		/* identifies the webelement with partialtext=Face */
		WebElement link = driver.findElement(By.partialLinkText("Face"));
		
		/* clicks on the webelement */
		link.click();
	}
}
