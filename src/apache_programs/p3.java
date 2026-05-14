package apache_programs;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/* program for writing the data in a new cell */
public class p3 {

	public static void main(String[] args) throws Throwable {
		/* reads the data from excel */
		FileInputStream f1 = new FileInputStream("./data/myexcel.xlsx");
		/* creates the workspace out of the data read from excel */
		Workbook book = WorkbookFactory.create(f1);
		/* retrieves the data from workspace */
		book.getSheet("demo").createRow(10).createCell(10).setCellValue("ashika");
		/* writes the data from workspace to excel */		                      
        FileOutputStream f2=new FileOutputStream("./data/myexcel.xlsx");        
        book.write(f2);
	
	}
}
