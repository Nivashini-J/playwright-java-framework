package pages;

import com.microsoft.playwright.Page;

import base.BaseTest;

public class HomePage extends BaseTest{
	
	private final Page page;
	private final String myInfo = "//span[text()='My Info']";
	private final String myInfo1 = "//span[text()='My Info123']";
	
	public HomePage(Page page) {
		this.page = page;
	}
	
	public void clickMyInfo() {
		page.locator(myInfo).click();
	}
	
	public void clickMyInfo1() {
		page.locator(myInfo1).click();
	}

}
