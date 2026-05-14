package apache_programs;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p4 {

	public static String getData(String sheetName,int r,int c) throws Throwable
	{
		FileInputStream f1 = new FileInputStream("./data/myexcel.xlsx");
		Workbook book = WorkbookFactory.create(f1);
		String d = book.getSheet(sheetName).getRow(r).getCell(c).
				                             getStringCellValue();
		return d;
	}
	
	public static void main(String[] args) throws Throwable{
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();		
		/*defines an implicitly wait of 30 sec*/
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies username and enters the data */
		driver.findElement(By.name("username")).sendKeys(getData("login", 1, 0));
		/* identifies password and enters the data */
		driver.findElement(By.name("pwd")).sendKeys(getData("login", 1, 1));
		/* identifies login button and clicks */
		driver.findElement(By.id("loginButton")).click();

	}
	
}
