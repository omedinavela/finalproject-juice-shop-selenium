package com.store.stepDefinitions;

import com.store.factory.HomePage;
import com.store.factory.OrderHistoryPage;
import com.store.util.Base;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public class OrderHistorySteps  extends Base {
    HomePage homePage = new HomePage(returnDriver());
    OrderHistoryPage orderHistoryPage = new OrderHistoryPage(returnDriver());
    @When("the user opens the order history page")
    public void the_user_opens_the_order_history_page() {
        homePage.goToOrderHistoryPage();
    }

    @Then("the order history should show at least {int} orders")
    public void the_order_history_should_show_at_least_orders(Integer expectedMin) {
        int actual = orderHistoryPage.getOrdersCount();
        Assert.assertTrue(
                actual >= expectedMin,
                "Expected at least " + expectedMin + " orders but found " + actual
        );
    }

    @Then("the user takes a screenshot of the order history with the last {int} orders")
    public void the_user_takes_a_screenshot_of_the_order_history_with_the_last_orders(
            Integer lastCount) throws IOException {

        // Hacemos scroll hasta las últimas órdenes (para que salgan en la imagen)
        orderHistoryPage.scrollToLastOrders(lastCount);

        // Screenshot con Selenium + lo adjuntamos al reporte de Cucumber
        /*byte[] screenshot = ((TakesScreenshot) returnDriver())
                .getScreenshotAs(OutputType.BYTES);

        scenario.attach(screenshot, "image/png",
                "order-history-last-" + lastCount);*/
        // Tomar screenshot
        File src = ((TakesScreenshot) returnDriver()).getScreenshotAs(OutputType.FILE);

        // Guardarlo en una carpeta del proyecto (por ejemplo target/screenshots)
        String fileName = "order-history-last-" + lastCount + ".png";
        File dest = new File("target/screenshots/" + fileName);
        dest.getParentFile().mkdirs(); // crea la carpeta si no existe

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot guardado en: " + dest.getAbsolutePath());
    }
}
