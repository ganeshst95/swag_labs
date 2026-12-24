package com.qa.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retryAnalyser implements IRetryAnalyzer{


private int count = 0;
private static final int Max_Retry = 2 ;

@Override
public boolean retry(ITestResult result) {
	if(count < Max_Retry) {
		count++;
		System.out.println("Retrying " + result.getName());
	return true;
	}
	return false;
}
}
