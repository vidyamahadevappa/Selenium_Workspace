package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for getTagName(), getAttribute() and getCssValue() */
public class p6 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies login button */
		WebElement login = driver.findElement(By.id("loginButton"));
		/* retrieves the tagname of the element */
		String tn = login.getTagName();
		System.out.println(tn);
		System.out.println("------------------------");

		/* retrieves the attribute of the element */
		String att1 = login.getAttribute("class");
		String att2 = login.getAttribute("href");
		String att3 = login.getAttribute("onclick");
		System.out.println(att1);
		System.out.println(att2);
		System.out.println(att3);
		System.out.println("------------------------");

		/* retrieves the css property of the element */
		String css1 = login.getCssValue("font-family");
		String css2 = login.getCssValue("font-size");
		System.out.println(css1);
		System.out.println(css2);

	}
}
