package com.qa.utils;

import org.testng.annotations.DataProvider;

public class DataProvider1 {

	@DataProvider(name= "logindata")
public Object [][] logindata() {
	return new Object [][] {
		{"standard_user", "secret_sauce"}

	};
}
}
