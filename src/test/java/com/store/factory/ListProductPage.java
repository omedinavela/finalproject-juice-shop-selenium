package com.store.factory;
import org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ListProductPage {
    WebDriver driver;
    WebDriverWait wait;
    //constructor
    public ListProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    @FindBy(css = "div.basket-btn-container button[aria-label='Add to Basket']")
    private List<WebElement> addToBasketButtons;

    private final By snackBarBy =
            By.cssSelector("simple-snack-bar, snack-bar-container, .mat-mdc-snack-bar-container");

    /** Devuelve true si hay al menos 1 resultado visible */
    public boolean hasAtLeastOneResult() {
        // Espera hasta que haya al menos un botón visible
        waitForProducts();
        return !addToBasketButtons.isEmpty();
    }
    /** Hace clic en el primer "Add to Basket" de la lista */
    public void clickFirstAddToBasket() {
        if (!hasAtLeastOneResult()) {
            throw new AssertionError("No search results to click.");
        }

        WebElement firstButton = addToBasketButtons.get(0);
        wait.until(ExpectedConditions.elementToBeClickable(firstButton)).click();
    }
    //====Metodos para el segundo scenario
    /** Espera a que cualquier snackbar que ya exista desaparezca (máx 3s) */
    private void waitOldSnackBarToDisappear() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(snackBarBy));
        } catch (TimeoutException e) {
            // Si no desaparece en 3s, seguimos y dejaremos que el click se defienda solo
        }
    }

    /** Espera el ciclo del snackbar NUEVO: aparece y luego desaparece (máx 4s) */
    private void waitNewSnackBarCycle() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
        try {
            WebElement snack = shortWait.until(
                    ExpectedConditions.visibilityOfElementLocated(snackBarBy)
            );
            shortWait.until(ExpectedConditions.invisibilityOf(snack));
        } catch (TimeoutException e) {
            // Si no aparece o no desaparece a tiempo, no rompemos el flujo
        }
    }

    private void safeClick(WebElement element) {
        int attempts = 0;
        while (attempts < 2) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element)).click();
                return;
            } catch (ElementClickInterceptedException e) {
                // Si algo (snackbar) se interpone, esperamos a que desaparezca y reintentamos
                waitOldSnackBarToDisappear();
            }
            attempts++;
        }
        // Último intento: si falla aquí, que reviente para ver el stacktrace
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
    /** Espera a que exista al menos 1 botón Add to Basket */
    private void waitForProducts() {
        // Espera hasta que la lista tenga tamaño > 0
        wait.until(driver -> !addToBasketButtons.isEmpty());
        // Y luego que todos sean visibles
        wait.until(ExpectedConditions.visibilityOfAllElements(addToBasketButtons));
    }
    /** Cantidad de productos visibles en el catálogo/listado */
    public int getProductCount() {
        waitForProducts();
        return addToBasketButtons.size();
    }

    public void clickAddToBasketByIndex(int index) {
        waitForProducts();

        if (index < 0 || index >= addToBasketButtons.size()) {
            throw new IllegalArgumentException(
                    "Index " + index + " is out of range. Total products: " + addToBasketButtons.size()
            );
        }
        // 1) Limpiar snackbar viejo
        waitOldSnackBarToDisappear();
        WebElement btn = addToBasketButtons.get(index);
        // 2) Click con reintento
        safeClick(btn);
        //wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
        // 3) Esperar snackbar nuevo de este producto
        waitNewSnackBarCycle();
    }
}
