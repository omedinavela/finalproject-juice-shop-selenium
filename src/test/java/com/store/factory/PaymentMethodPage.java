package com.store.factory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PaymentMethodPage {
    WebDriver driver;
    WebDriverWait wait;
    //constructor
    public PaymentMethodPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ====== ACORDEÓN "Add new card" ======

    // Header del panel (para abrir/cerrar)
    @FindBy(xpath = "//mat-expansion-panel-header[.//mat-panel-title[normalize-space()='Add new card']]")
    private WebElement hdrAddNewCard;

    // Name
    @FindBy(xpath = "//mat-expansion-panel[.//mat-panel-title[normalize-space()='Add new card']]//mat-form-field[.//mat-label[normalize-space()='Name']]//input")
    private WebElement txtName;

    // Card Number
    @FindBy(xpath = "//mat-expansion-panel[.//mat-panel-title[normalize-space()='Add new card']]//mat-form-field[.//mat-label[normalize-space()='Card Number']]//input")
    private WebElement txtCardNumber;

    // Expiry Month (select)
    @FindBy(xpath = "//mat-expansion-panel[.//mat-panel-title[normalize-space()='Add new card']]//mat-form-field[.//mat-label[normalize-space()='Expiry Month']]//select")
    private WebElement cbxExpiryMonth;

    // Expiry Year (select)
    @FindBy(xpath = "//mat-expansion-panel[.//mat-panel-title[normalize-space()='Add new card']]//mat-form-field[.//mat-label[normalize-space()='Expiry Year']]//select")
    private WebElement cbxExpiryYear;

    // Botón Submit (el send)
    @FindBy(xpath = "//mat-expansion-panel[.//mat-panel-title[normalize-space()='Add new card']]//button[@id='submitButton']")
    private WebElement btnSubmitCard;

    // Todas las filas de la tabla de tarjetas
    @FindBy(css = "mat-table.cdk-table mat-row")
    private List<WebElement> paycardRows;

    // ====== ACCIONES ======

    // Abre el panel (por si estuviera cerrado)
    public void openAddNewCardPanel() {
        wait.until(ExpectedConditions.visibilityOf(hdrAddNewCard));
        // Leemos si está expandido
        String expanded = hdrAddNewCard.getAttribute("aria-expanded");
        if (!"true".equals(expanded)) {
            // Solo si NO está abierto, lo clickeamos para expandirlo
            wait.until(ExpectedConditions.elementToBeClickable(hdrAddNewCard)).click();
            // Y esperamos a que se marque como expandido
            wait.until(ExpectedConditions.attributeToBe(hdrAddNewCard, "aria-expanded", "true"));
        }
    }

    public void typeName(String name) {
        wait.until(ExpectedConditions.visibilityOf(txtName)).clear();
        txtName.sendKeys(name);
    }

    public void typeCardNumber(String cardNumber) {
        wait.until(ExpectedConditions.visibilityOf(txtCardNumber)).clear();
        txtCardNumber.sendKeys(cardNumber);
    }

    public void selectExpiryMonth(String monthValue) {
        wait.until(ExpectedConditions.visibilityOf(cbxExpiryMonth));
        Select select = new Select(cbxExpiryMonth);
        // En el HTML el valor es "1", "2", ..., "12"
        select.selectByValue(monthValue);
    }

    public void selectExpiryYear(String yearValue) {
        wait.until(ExpectedConditions.visibilityOf(cbxExpiryYear));
        Select select = new Select(cbxExpiryYear);
        // Valores tipo "2080", "2081", etc.
        select.selectByValue(yearValue);
    }

    public void clickSubmitPayCard() {
        wait.until(ExpectedConditions.elementToBeClickable(btnSubmitCard)).click();

    }

    // Metodo helper para llenar TODO el formulario:
    public void fillOutNewCard(String name, String number, String month, String year) {
        openAddNewCardPanel();
        typeName(name);
        typeCardNumber(number);
        selectExpiryMonth(month);
        selectExpiryYear(year);

    }
    public void submitPayCard(){
        clickSubmitPayCard();
    }
    public void addNewCard(){
        openAddNewCardPanel();
    }
    // Verifica si en la tabla existe una dirección cuyo nombre coincida con el valor esperado.
    /*public boolean isPayCardVisibleByName(String name) {
        wait.until(ExpectedConditions.visibilityOfAllElements(paycardRows));

        return paycardRows.stream().anyMatch(row -> {
            WebElement nameCell = row.findElement(By.cssSelector("mat-cell.cdk-column-Name"));
            String cellText = nameCell.getText().trim();
            return cellText.equalsIgnoreCase(name);
        });
    }*/
    public boolean isPayCardVisibleByName(String name) {
        try {
            return wait.until(driver -> {
                // Re-evaluamos las filas cada vez
                for (WebElement row : paycardRows) {
                    WebElement nameCell = row.findElement(By.cssSelector("mat-cell.cdk-column-Name"));
                    String cellText = nameCell.getText().trim();
                    if (cellText.equalsIgnoreCase(name)) {
                        return true;
                    }
                }
                return false;
            });
        } catch (Exception e) {
            return false;
        }
    }

}
