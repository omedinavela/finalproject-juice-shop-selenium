package com.store.factory;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;
    //constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    // Botón Checkout
    @FindBy(id = "checkoutButton")
    private WebElement btnCheckout;

    private final By snackBarBy = By.cssSelector("snack-bar-container, .mat-mdc-snack-bar-container");
    // Todos los radio buttons de las filas de dirección
    @FindBy(css = "mat-table.address-table mat-row mat-radio-button")
    private List<WebElement> addressRadios;

    // Todos los radio buttons de las filas de deliverys
    @FindBy(css = "mat-table.cdk-table mat-row mat-radio-button")
    private List<WebElement> deliverysRadios;

    // Todos los radio buttons de las filas de deliverys
    @FindBy(css = "mat-table.cdk-table mat-row mat-radio-button")
    private List<WebElement> paymentsRadios;

    @FindBy(css = "button[aria-label='Proceed to payment selection']")
    private WebElement btnContinueDelivery;

    @FindBy(css = "button[aria-label='Proceed to delivery method selection']")
    private WebElement btnContinuePayment;

    @FindBy(css = "button[aria-label='Proceed to review']")
    private WebElement btnContinueCheckout;

    @FindBy(xpath = "//mat-card//h1[contains(normalize-space(),'Thank you for your purchase')]")
    private WebElement lblOrderConfirmation;

    private void waitSnackBarToDisappear() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(snackBarBy));
        } catch (TimeoutException e) {
            // Si nunca aparece o tarda más de 10s, seguimos igual
        }
    }
    public void clickCheckout() {
        waitSnackBarToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(btnCheckout)).click();
    }
    public void submitCheckout() {
        clickCheckout();
    }
    //=====METODOS=====
    /** Selecciona la dirección por índice */
    public void selectAddressByIndex(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(addressRadios));

        if (addressRadios.size() <= index) {
            throw new IllegalArgumentException(
                    "There are only " + addressRadios.size() + " addresses, cannot select index " + index
            );
        }
        WebElement radio = addressRadios.get(index);
        wait.until(ExpectedConditions.elementToBeClickable(radio)).click();
    }
    /** Selecciona la segunda dirección (index 1) y hace click en Continue */
    public void selectSecondAddress() {
        selectAddressByIndex(1); // segunda fila

    }
    /** Selecciona la segunda dirección (index 0) y hace click en Continue */
    public void selectPrimaryAddressAndContinue() {
        selectAddressByIndex(0); // primera fila
    }

    /** Selecciona el delivery por índice*/
    public void selectDeliverysByIndex(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(deliverysRadios));

        if (deliverysRadios.size() <= index) {
            throw new IllegalArgumentException(
                    "There are only " + deliverysRadios.size() + " deliverys, cannot select index " + index
            );
        }
        WebElement radio = deliverysRadios.get(index);
        wait.until(ExpectedConditions.elementToBeClickable(radio)).click();
    }
    /** Selecciona la tercera dirección (index 2) y hace click en Continue */
    public void selectThirdDelivery() {
        selectDeliverysByIndex(2); // tercera fila

    }

    /** Selecciona el payment por índice*/
    public void selectPaymentsByIndex(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(paymentsRadios));

        if (paymentsRadios.size() <= index) {
            throw new IllegalArgumentException(
                    "There are only " + paymentsRadios.size() + " deliverys, cannot select index " + index
            );
        }
        WebElement radio = paymentsRadios.get(index);
        wait.until(ExpectedConditions.elementToBeClickable(radio)).click();
    }
    /** Selecciona la tercera dirección (index 0) y hace click en Continue */
    public void selectFirstPayment() {
        selectPaymentsByIndex(0); // primera fila

    }
    public void continueDelivery() {
        wait.until(ExpectedConditions.elementToBeClickable(btnContinueDelivery)).click();
    }
    public void continuePayment() {
        wait.until(ExpectedConditions.elementToBeClickable(btnContinuePayment)).click();
    }
    public void continueCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(btnContinueCheckout)).click();
    }
    public String getOrderConfirmationMessage() {
        return wait.until(ExpectedConditions
                        .visibilityOf(lblOrderConfirmation))
                .getText()
                .trim();
    }

}
