package com.qa.tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.pages.Swag_labs_login_page;
import com.qa.utils.ConfigReader;

import com.qa.utils.logindatasupplier;

public class swag_labs_login_test extends BaseTest {

  
    //(dataProvider = "EloginData", dataProviderClass = logindatasupplier.class)
	// public void loginTest(String user, String pass) {
	@Test
	 public void loginTest() {
        Swag_labs_login_page loginPage = new Swag_labs_login_page(driver);
        loginPage.enter_user_name(ConfigReader.get("username"));
        loginPage.enter_password(ConfigReader.get("password"));
        loginPage.click_on_loginbtn();
        System.out.println("Successfully test class executed..... ");
      
//        if (user.equals("locked_out_user")) {
//            Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
//        } else {
//            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
//        }
    }
}