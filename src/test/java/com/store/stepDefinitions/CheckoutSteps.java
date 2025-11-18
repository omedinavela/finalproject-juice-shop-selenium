package com.store.stepDefinitions;

import com.store.factory.CheckoutPage;
import com.store.factory.ListProductPage;
import com.store.util.Base;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;


public class CheckoutSteps extends Base {
	CheckoutPage checkoutPage = new CheckoutPage(returnDriver());

	@When("the user starts the checkout process")
	public void the_user_starts_the_checkout_process() {
		checkoutPage.clickCheckout();
	}
	@When("the user selects the second saved address")
	public void the_user_selects_the_second_saved_address() {
		checkoutPage.selectSecondAddress();
		checkoutPage.continueDelivery();
	}
	@When("the user selects the standar delivery")
	public void the_user_selects_the_standar_delivery() {
		checkoutPage.selectThirdDelivery();
		checkoutPage.continuePayment();
	}
	@When("the user selects the first saved payment method")
	public void the_user_selects_the_first_saved_payment_method() {
		checkoutPage.selectFirstPayment();
		checkoutPage.continueCheckout();
	}
	@When("the user confirms the order")
	public void the_user_confirms_the_order() {
		checkoutPage.submitCheckout();
	}
	@Then("an order confirmation message should be displayed")
	public void an_order_confirmation_message_should_be_displayed() {
		String actualMessage = checkoutPage.getOrderConfirmationMessage();
		String expectedFragment = "Thank you for your purchase";

		Assert.assertTrue(
				actualMessage.contains(expectedFragment),
				"Expected order confirmation message to contain: '"
						+ expectedFragment + "' but was: '" + actualMessage + "'"
		);
	}

}
