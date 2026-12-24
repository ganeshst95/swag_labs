package com.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class dashboard_page {

	public dashboard_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}



@FindBy(xpath = "//a[@id=\"inventory_sidebar_link\"]" ) private WebElement All_Items;
@FindBy(id = "react-burger-menu-btn" ) private WebElement lines;
@FindBy(id = "" ) private WebElement d;

public void clickon3lines(WebDriver driver) {
	WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
	 w.until(ExpectedConditions.elementToBeClickable(lines)).click();
	}
	public void click_on_All_Items(WebDriver driver) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
		 w.until(ExpectedConditions.elementToBeClickable(All_Items)).click();
		All_Items.click();
}
}
