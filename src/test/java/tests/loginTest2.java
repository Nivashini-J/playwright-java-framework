package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class loginTest2 extends BaseTest {

	@Test
	public void test() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page.");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Adding Username.");
		loginpage.addUserName("Admin");
		test.info("Adding Password.");
		loginpage.addPassword("admin123");
		test.info("Clicking on Login Button.");
		loginpage.clickLoginButton();
		test.info("Checking Home Page.");
		homepage.clickMyInfo();
		test.info("All steps are completed.");
	}

	@Test
	public void test2() {

		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");

	}

	@Test
	public void test3() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page.");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Adding Username.");
		loginpage.addUserName("Admin");
		test.info("Adding Password.");
		loginpage.addPassword("admin123");
		test.info("Clicking on Login Button.");
		loginpage.clickLoginButton();
		test.info("Checking Home Page.");
		homepage.clickMyInfo1();
		test.info("All steps are completed.");
	}

}
