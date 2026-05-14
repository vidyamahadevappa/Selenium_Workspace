package POM_pages;

import org.openqa.selenium.WebDriver;

public class initialisePages {

	public actitimeLogin_page2 actitimeLogin;
	public actitimeEnterTimeTrack_page2 actitimeEnterTimeTrack;
	public actitimeUserList_page2 actitimeUserList;
	public addUser_page2 addUser;

	public initialisePages(WebDriver driver) {
		
		this.actitimeLogin=new actitimeLogin_page2(driver);
		this.actitimeEnterTimeTrack=new actitimeEnterTimeTrack_page2(driver);
		this.actitimeUserList=new actitimeUserList_page2(driver);
		this.addUser=new addUser_page2(driver);
	}
	

}
