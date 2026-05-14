package apache_programs;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/*program for over writing the data*/
public class p2 {
	public static void main(String[] args) throws Throwable {
		/* reads the data from excel */
		FileInputStream f1 = new FileInputStream("./data/myexcel.xlsx");
		/* creates the workspace out of the data read from excel */
		Workbook book = WorkbookFactory.create(f1);
		/* retrieves the data from workspace */
		book.getSheet("demo").getRow(2).getCell(0).setCellValue("disha");
		/* writes the data from workspace to excel */		                      
        FileOutputStream f2=new FileOutputStream("./data/myexcel.xlsx");        
        book.write(f2);
	
	}
}
