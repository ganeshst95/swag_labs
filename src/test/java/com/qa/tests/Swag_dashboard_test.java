package com.qa.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.pages.Swag_labs_login_page;
import com.qa.pages.dashboard_page;
import com.qa.utils.ConfigReader;

public class Swag_dashboard_test extends BaseTest{
@Test
	public void dashboard_testing() {
	
	Swag_labs_login_page loginPage = new Swag_labs_login_page(driver);
    loginPage.enter_user_name(ConfigReader.get("username"));
    loginPage.enter_password(ConfigReader.get("password"));
    loginPage.click_on_loginbtn();
    System.out.println("logged in....");
	dashboard_page dash = new dashboard_page(driver);
	System.out.println("moving....");
	//Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	dash.clickon3lines(driver);
	System.out.println("moving.123...");
	dash.click_on_All_Items(driver);
	System.out.println("moving....4444444");
}
}
