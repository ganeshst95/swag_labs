package com.qa.utils;

import org.testng.annotations.DataProvider;

public class logindatasupplier {
	@DataProvider(name = "loginData")
	public Object[][] loginDataProvider() {
	    return new Object[][] {
	        {"standard_user", "secret_sauce"},
	        {"locked_out_user", "secret_sauce"},
	        {"problem_user", "secret_sauce"},
	        {"performance_glitch_user", "secret_sauce"}
	    };
	}

	@DataProvider(name = "EloginData")
	public Object[][] excelLoginData() {
	    return ExcelUtil.getData("LoginData2.xlsx", "Login");
	}
		}


