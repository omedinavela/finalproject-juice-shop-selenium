package com.store.stepDefinitions;

import com.store.factory.HomePage;
import com.store.factory.LoginPage;
import com.store.factory.PaymentMethodPage;
import com.store.util.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class PaymentMethodSteps extends Base {
    HomePage homePage = new HomePage(returnDriver());
    LoginPage loginPage = new LoginPage(returnDriver());
    PaymentMethodPage paymentMethodPage = new PaymentMethodPage(returnDriver());

    // ========== GIVEN DEL ESCENARIO ==========
    @Given("the user is on the payment methods page")
    public void the_user_is_on_the_payment_methods_page() {
        homePage.goToPaymentMethodsPage();
    }

    // ========== WHEN ==========
    @When("the user adds a new payment card with name {string}, card number {string}, expiry month {string} and expiry year {string}")
    public void the_user_adds_a_new_payment_card_with_name_card_number_expiry_month_and_expiry_year(
            String name,
            String cardNumber,
            String expiryMonth,
            String expiryYear) {
        paymentMethodPage.addNewCard();
        paymentMethodPage.fillOutNewCard(name, cardNumber, expiryMonth, expiryYear);
        paymentMethodPage.submitPayCard();
    }

    // ========== THEN ==========
    @Then("the new payment card for {string} should be displayed in the saved payment methods list")
    public void the_new_payment_card_for_should_be_displayed_in_the_saved_payment_methods_list(String name) {

        boolean exists = paymentMethodPage.isPayCardVisibleByName(name);

        Assert.assertTrue(
                exists,
                "The payment card for '" + name + "' was not found in the saved payment methods list"
        );
    }
}
