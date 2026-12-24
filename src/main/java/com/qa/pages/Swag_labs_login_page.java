package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_labs_login_page {

    @FindBy(id = "user-name") private WebElement username;
    @FindBy(id = "password") private WebElement password;
    @FindBy(id = "login-button") private WebElement loginbtn;
    @FindBy(css = "[data-test='error']") private WebElement errorMessage;

    public Swag_labs_login_page(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void enter_user_name(String user) {
        username.sendKeys(user);
    }

    public void enter_password(String pass) {
        password.sendKeys(pass);
    }

    public void click_on_loginbtn() {
        loginbtn.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}