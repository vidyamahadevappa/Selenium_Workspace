package findElements_programs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/* program to print the title and price of all the shoes */
public class p3 {
	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.flipkart.com/");
		/* identifies close button and clicks */
		driver.findElement(By.xpath("//button[@class='_2KpZ6l _2doB4z']")).click();
		/* identifies search box and enters woodland shoes into it */
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("woodland shoes");
		/* identifies close button and clicks */
		driver.findElement(By.xpath("//button[@class='L0Z3Pu']")).click();
		/* pauses the program for 3 sec */
		Thread.sleep(3000);
        /* identifies the title of all the shoes */
		List<WebElement> titles = driver.findElements
				            (By.xpath("//a[@class='IRpwTa']"));

		/* prints the title of every shoe */
		for (WebElement lv : titles) {
			String title = lv.getText();
			System.out.println(title);
		}
		 /* identifies the price of all the shoes */
		List<WebElement> prices = driver.findElements
				(By.xpath("//a[@class='IRpwTa']/..//div[@class='_30jeq3']"));
		/* prints the price of every shoe */
		for (WebElement lv : prices) {
			String price = lv.getText();
			System.out.println(price);
		}
		System.out.println("-----------------------------");
		
        /* prints the title and the price */
		for (int i = 0; i <titles.size(); i++) {
			String title = titles.get(i).getText();
			String price = prices.get(i).getText();
			System.out.println(title+"="+price);
		}
		
		
        /* closes the browser */
		driver.quit();
	}
}
