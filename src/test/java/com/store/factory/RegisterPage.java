package com.store.factory;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    WebDriver driver;
    WebDriverWait wait;
    // Email*
    @FindBy(id = "emailControl")
    private WebElement txtEmail;

    // Password*
    @FindBy(id = "passwordControl")
    private WebElement txtPassword;

    // Repeat Password*
    @FindBy(id = "repeatPasswordControl")
    private WebElement txtRepeatPassword;

    // Combo de Security Question*
    @FindBy(css = "mat-select[name='securityQuestion']")
    private WebElement cmbSecurityQuestion;

    // Answer*
    @FindBy(id = "securityAnswerControl")
    private WebElement txtSecurityAnswer;

    // Botón Register
    @FindBy(id = "registerButton")
    private WebElement btnRegister;

    // Mensaje tipo snackbar/toast
    @FindBy(css = "simple-snack-bar div[matsnackbarlabel]")
    private WebElement lblSnackBarMessage;

    //====Acciones=====

    public void typeEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(txtEmail)).clear();
        txtEmail.sendKeys(email);
    }

    public void typePassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(txtPassword)).clear();
        txtPassword.sendKeys(password);
    }

    public void typeRepeatPassword(String repeatPassword) {
        wait.until(ExpectedConditions.visibilityOf(txtRepeatPassword)).clear();
        txtRepeatPassword.sendKeys(repeatPassword);
    }

    /*
     * Selecciona la pregunta de seguridad por el texto visible.
     * Ejemplo: "Mother's maiden name?"
     */
    public void selectSecurityQuestion(String questionText) {
        // 1. Abrir el combo
        wait.until(ExpectedConditions.elementToBeClickable(cmbSecurityQuestion)).click();

        // 2. Buscar la opción por texto dentro de los mat-option
        String xpath = "//mat-option//span[contains(@class,'mdc-list-item__primary-text') " +
                "and normalize-space(.)=\"" + questionText + "\"]";

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );

        // 3. Click en la opción
        option.click();
    }

    public void typeSecurityAnswer(String answer) {
        wait.until(ExpectedConditions.visibilityOf(txtSecurityAnswer)).clear();
        txtSecurityAnswer.sendKeys(answer);
    }

    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(btnRegister)).click();
    }
    //constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }



    public void fillOutRegisterForm(String email, String password, String securityQuestion, String answer) {
       typeEmail(email);
       typePassword(password);
       typeRepeatPassword(password);
       selectSecurityQuestion(securityQuestion);
       typeSecurityAnswer(answer);
    }
    public void submitRegister(){
        clickRegister();
    }
    public String getSuccessRegistrationMessage() {
        WebElement msg = wait.until(ExpectedConditions.visibilityOf(lblSnackBarMessage));
        String text = msg.getText().trim();
        System.out.println(">>> Snackbar text capturado: [" + text + "]");
        return text;
    }
/*
    public void sendDataForNewAccount() {
    	registerButton.submit();
    }

    public boolean isRegisterSuccessPageDisplayed() {
        try {
            return messageText.isDisplayed();
        } catch (NoSuchElementException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public String getMessage() {
		return messageText.getText();
    }
*/
}
