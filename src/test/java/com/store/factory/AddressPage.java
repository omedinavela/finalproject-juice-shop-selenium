package com.store.factory;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddressPage {
    WebDriver driver;
    WebDriverWait wait;
    //constructor
    public AddressPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    //====PageFactory====
    @FindBy(css = "button[routerlink='/address/create']")
    private WebElement btnNewAddress;

    // Country*
    @FindBy(css = "input[placeholder='Please provide a country.']")
    private WebElement txtCountry;

    // Name*
    @FindBy(css = "input[placeholder='Please provide a name.']")
    private WebElement txtName;

    // Mobile Number*
    @FindBy(css = "input[placeholder='Please provide a mobile number.']")
    private WebElement txtMobileNumber;

    // ZIP Code*
    @FindBy(css = "input[placeholder='Please provide a ZIP code.']")
    private WebElement txtZipCode;

    // Address*  (suele ser textarea, pero también tiene placeholder)
    @FindBy(css = "textarea[placeholder='Please provide an address.']")
    private WebElement txtAddress;

    // City*
    @FindBy(css = "input[placeholder='Please provide a city.']")
    private WebElement txtCity;

    // State
    @FindBy(css = "input[placeholder='Please provide a state.']")
    private WebElement txtState;

    // botón submit*
    @FindBy(id = "submitButton")
    private WebElement btnSubmit;

    // el touch-target dentro del botón
    @FindBy(css = "#submitButton .mat-mdc-button-touch-target")
    private WebElement btnSubmitTouchTarget;

    // Todas las filas de la tabla de direcciones
    @FindBy(css = "mat-table.address-table mat-row")
    private List<WebElement> addressRows;

    //====Acciones=====

    public void typeCountry(String country) {
        wait.until(ExpectedConditions.visibilityOf(txtCountry)).clear();
        txtCountry.sendKeys(country);
    }
    public void typeName(String name) {
        wait.until(ExpectedConditions.visibilityOf(txtName)).clear();
        txtName.sendKeys(name);
    }
    public void typeMobile(String mobil) {
        wait.until(ExpectedConditions.visibilityOf(txtMobileNumber)).clear();
        txtMobileNumber.sendKeys(mobil);
    }
    public void typeZip(String zip) {
        wait.until(ExpectedConditions.visibilityOf(txtZipCode)).clear();
        txtZipCode.sendKeys(zip);
    }
    public void typeAddress(String address) {
        wait.until(ExpectedConditions.visibilityOf(txtAddress)).clear();
        txtAddress.sendKeys(address);
    }
    public void typeCity(String city) {
        wait.until(ExpectedConditions.visibilityOf(txtCity)).clear();
        txtCity.sendKeys(city);
    }
    public void typeState(String state) {
        wait.until(ExpectedConditions.visibilityOf(txtState)).clear();
        txtState.sendKeys(state);
    }
    public void clickNewAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNewAddress)).click();
    }
    public void clickSubmit() {
        //wait.until(ExpectedConditions.elementToBeClickable(btnSubmitTouchTarget)).click();
        // Primero esperamos a que el botón esté visible y habilitado
        wait.until(ExpectedConditions.elementToBeClickable(btnSubmit));

        try {
            // Opcional: aseguramos que esté en pantalla
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", btnSubmit
            );

            // Intento de click “normal”
            btnSubmit.click();

        } catch (ElementClickInterceptedException e) {
            // Si Angular mete capas internas que interceptan el click,
            // disparamos el click directamente por JavaScript
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSubmit);
        }
    }

    //====Métodos====
    public void fillOutAddressForm(String country, String name, String mobile, String zip,String address,String city,String state) {
        typeCountry(country);
        typeName(name);
        typeMobile(mobile);
        typeZip(zip);
        typeAddress(address);
        typeCity(city);
        typeState(state);
    }
    public void submitAddress(){
        clickSubmit();
    }
    public void addNewAddress(){
        clickNewAddress();
    }

    // Verifica si en la tabla existe una dirección cuyo nombre coincida con el valor esperado.
    public boolean isAddressVisibleByName(String name) {
        wait.until(ExpectedConditions.visibilityOfAllElements(addressRows));

        return addressRows.stream().anyMatch(row -> {
            WebElement nameCell = row.findElement(By.cssSelector("mat-cell.cdk-column-Name"));
            String cellText = nameCell.getText().trim();
            return cellText.equalsIgnoreCase(name);
        });
    }
}
