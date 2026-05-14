package findElements_programs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program to print the title and price  the shoes which are above 3000*/
public class p4 {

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

		 /* identifies the price of all the shoes */
		List<WebElement> prices = driver.findElements
				(By.xpath("//a[@class='IRpwTa']/..//div[@class='_30jeq3']"));
	
		
        /* prints the title and the price */
		for (int i = 0; i <titles.size(); i++) {
			String title = titles.get(i).getText();
			String price = prices.get(i).getText();
			int pri = Integer.parseInt(price.substring(1).replace(",", ""));
			if(pri>=3000)
			{
			System.out.println(title+"="+pri);
			}
		}
		
		
        /* closes the browser */
		driver.quit();
	}
}
