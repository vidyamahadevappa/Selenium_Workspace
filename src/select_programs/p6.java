package select_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p6 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.google.com");

		driver.findElement(By.name("q"))
				.sendKeys("Selenium");

		System.out.println("Success");

		driver.quit();
	}
}
