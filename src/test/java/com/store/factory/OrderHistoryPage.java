package com.store.factory;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.time.Duration;

public class OrderHistoryPage {
    WebDriver driver;
    WebDriverWait wait;
    //constructor
    public OrderHistoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    // Todas las filas de la tabla de órdenes
    @FindBy(css = "mat-table.cdk-table mat-row")
    private List<WebElement> orderRows;

    /*===METODOS====*/
    //Cantidad de Pedidos en el Historial
    public int getOrdersCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(orderRows));
        return orderRows.size();
    }
    //Hace scroll hasta la última orden (para el screenshot)
    public void scrollToLastOrders(int lastCount) {
        if (orderRows.isEmpty()) return;

        // Simplemente usamos la última fila
        WebElement lastRow = orderRows.get(orderRows.size() - 1);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", lastRow);
    }
}
