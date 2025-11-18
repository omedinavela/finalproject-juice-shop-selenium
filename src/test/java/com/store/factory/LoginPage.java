package com.store.factory;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

	WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "snack-bar-container")
    private WebElement snackBarContainer;

    // Email*
    @FindBy(id = "email")
    private WebElement txtEmail;

    // Password*
    @FindBy(id = "password")
    private WebElement txtPassword;

    // Botón Login
    @FindBy(id = "loginButton")
    private WebElement btnLogin;

    @FindBy(css = "#newCustomerLink a")
    private WebElement registerLink;

    @FindBy(css = "div.error.ng-star-inserted")
    private WebElement lblLoginError;

    //====Acciones=====

    public void typeEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(txtEmail)).clear();
        txtEmail.sendKeys(email);
    }

    public void typePassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(txtPassword)).clear();
        txtPassword.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
    }

    //====Métodos====
    public void fillOutLoginForm(String email, String password) {
        typeEmail(email);
        typePassword(password);
    }
    public void submitLogin(){
        clickLogin();
    }
    private void waitSnackBarToDisappear() {
        try {
            wait.until(ExpectedConditions.invisibilityOf(snackBarContainer));
        } catch (TimeoutException e) {

        }
    }
    public void goToRegisterPage() {
        waitSnackBarToDisappear(); // primero me aseguro que el toast ya no tape nada
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }
    public String getLoginErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(lblLoginError)).getText().trim();
    }
/*
	//Object repository
    @FindBy(xpath = "//a[text()='Log in']")
    private WebElement loginLink;

    @FindBy(name = "Email")
    private WebElement emailField;

    @FindBy(name = "Password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[text()='Log in']")
    private WebElement loginButton;

    // constructor with PageFactory for initiate all the page objects
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void fillOutForm(String user, String pas) {

    }

    // actions or functions that require the automation process
    public void setEmail(String email) {
    	emailField.sendKeys(email);
    }

    public void setPassword(String password) {
    	passwordField.sendKeys(password);
    }

    public void navigateToLoginPage() {
    	loginLink.click();
    }

    public void doLogin() {
    	loginButton.submit();
    }

    public void doLoginUser(String email, String password) {
    	//implement me
    }

    public void isDashboardPageDisplayed() {
    	//implement me
    }*/

}
