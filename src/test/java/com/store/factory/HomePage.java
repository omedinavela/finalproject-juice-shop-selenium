package com.store.factory;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    private Actions actions;
    //constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    // Botón para cerrar el banner de bienvenida
    @FindBy(css = "button[aria-label='Close Welcome Banner']")
    private WebElement btnCloseWelcomeBanner;

    // Botón "Me want it!" de cookies
    @FindBy(css = "a[aria-label='dismiss cookie message']")
    private WebElement btnDismissCookie;

    // Opción Account
    @FindBy(id = "navbarAccount")
    private WebElement accountLink;

    // Opción Login
    @FindBy(id = "navbarLoginButton")
    private WebElement loginLink;

    @FindBy(id = "navbarLogoutButton")
    private WebElement logoutLink;

    // Opción "Orders & Payment" del menú Account
    @FindBy(xpath = "//button[@role='menuitem']//span[normalize-space()='Orders & Payment']/..")
    private WebElement optOrdersAndPayment;

    @FindBy(css = "button[routerlink='/address/saved']")
    private WebElement addressesLink;

    @FindBy(css = "button[routerlink='/saved-payment-methods']")
    private WebElement paymentMethodsLink;

    @FindBy(css = "button[routerlink='/order-history']")
    private WebElement orderHistoryLink;

    // Campo de búsqueda de la barra superior
    @FindBy(css = "app-mat-search-bar#searchQuery input[matinput][type='text'][autocapitalize='none']")
    private WebElement txtSearch;

    // Localizador del input de búsqueda (no PageFactory)
    private final By searchInputBy =
            By.cssSelector("app-mat-search-bar#searchQuery input[matinput]");

    // Icono de lupa que abre la barra de búsqueda
    @FindBy(css = "app-mat-search-bar#searchQuery mat-icon.mat-search_icon-search")
    private WebElement btnSearchIcon;

    @FindBy(css = "button[routerlink='/basket']")
    private WebElement yourBasketLink;

    @FindBy(css = "button[routerlink='/search']")
    private WebElement searchLink;

    //====ACCIONES====
    private boolean isSearchInputVisible() {
        try {
            WebElement input = driver.findElement(searchInputBy);
            return input.isDisplayed() && input.isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    /** Abre la barra de búsqueda SOLO si el input no está visible */
    private void openSearchBarIfNeeded() {
        if (isSearchInputVisible()) {
            // Ya está abierta, no tocamos nada
            return;
        }

        // Intentar hacer click en el ícono de búsqueda
        WebElement icon = wait.until(ExpectedConditions.visibilityOf(btnSearchIcon));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(icon)).click();
        } catch (ElementClickInterceptedException e) {
            // Si algo se interpone, forzamos click con JS
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", icon);
        }

        // Esperar a que el input aparezca
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputBy));
    }

    public void searchFor(String text) {
        // 1) Asegurarnos de que la barra esté abierta
        openSearchBarIfNeeded();

        // 2) Localizar SIEMPRE un input fresco y clickable
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInputBy)
        );

        // 3) Dar foco y limpiar bien
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.DELETE);

        // 4) Escribir y ENTER
        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);
    }
    //====Métodos====
    public void goToLoginPage() {
        closeWelcomeBannerIfPresent();
        closeCookieMessageIfPresent();
        wait.until(ExpectedConditions.elementToBeClickable(accountLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }
    public void goToSearchProductsPage() {
        wait.until(ExpectedConditions.elementToBeClickable(searchLink)).click();
    }

    public void goToBasketPage() {
        wait.until(ExpectedConditions.elementToBeClickable(yourBasketLink)).click();
    }
    public void goToAddressesPage() {
        // 1. Abrir menú Account
        wait.until(ExpectedConditions.elementToBeClickable(accountLink)).click();
        // 2. Abrir submenú Orders & Payment (hover o click)
        WebElement orders = wait.until(
                ExpectedConditions.visibilityOf(optOrdersAndPayment)
        );
        // Opción A: hover
        actions.moveToElement(orders).perform();
        wait.until(ExpectedConditions.elementToBeClickable(addressesLink)).click();
    }
    public void goToPaymentMethodsPage() {
        // 1. Abrir menú Account
        wait.until(ExpectedConditions.elementToBeClickable(accountLink)).click();
        // 2. Abrir submenú Orders & Payment (hover o click)
        WebElement orders = wait.until(
                ExpectedConditions.visibilityOf(optOrdersAndPayment)
        );
        // Opción A: hover
        actions.moveToElement(orders).perform();
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodsLink)).click();
    }
    public void goToOrderHistoryPage() {
        // Abrir menú Account
        wait.until(ExpectedConditions.elementToBeClickable(accountLink)).click();

        // Mostrar submenú "Orders & Payment"
        WebElement orders = wait.until(
                ExpectedConditions.visibilityOf(optOrdersAndPayment)
        );
        actions.moveToElement(orders).perform();

        // Click en "Order History"
        wait.until(ExpectedConditions.elementToBeClickable(orderHistoryLink)).click();
    }
    private void closeWelcomeBannerIfPresent() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(btnCloseWelcomeBanner))
                    .click();
        } catch (TimeoutException | NoSuchElementException e) {

        }
    }

    private void closeCookieMessageIfPresent() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(btnDismissCookie))
                    .click();
        } catch (TimeoutException | NoSuchElementException e) {
            // si no aparece, seguimos normal
        }
    }
    public boolean isLogoutMenuDisplayed() {

        wait.until(ExpectedConditions.elementToBeClickable(accountLink)).click();
        // Espera a que aparezca la opción Log out
        return wait.until(ExpectedConditions.visibilityOf(logoutLink)).isDisplayed();
    }
}
