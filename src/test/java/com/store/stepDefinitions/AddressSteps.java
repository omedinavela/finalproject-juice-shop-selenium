package com.store.stepDefinitions;

import com.store.factory.AddressPage;
import com.store.factory.HomePage;
import com.store.factory.LoginPage;
import com.store.util.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AddressSteps extends Base {
    HomePage home = new HomePage(returnDriver());
    LoginPage login = new LoginPage(returnDriver());
    AddressPage address = new AddressPage(returnDriver());

    // ========== GIVEN DEL ESCENARIO ==========
    @Given("the user is on the address page")
    public void the_user_is_on_the_address_page() {
        home.goToAddressesPage();

    }

    //====== WHEN del Scenario Outline ======
    @When("the user adds a new address with country {string}, name {string}, mobile {string}, zip code {string}, address {string}, city {string} and state {string}")
    public void the_user_adds_a_new_address_with_all_fields(String country, String name,String mobile,String zipCode,String address_,String city,String state) {
        address.addNewAddress();
        address.fillOutAddressForm(country, name, mobile, zipCode, address_, city, state);
        address.submitAddress();
    }

    //====== THEN ======
    @Then("the new address {string} should be displayed in the address list")
    public void the_new_address_should_be_displayed_in_the_address_list(String name) {
        boolean exists = address.isAddressVisibleByName(name);
        Assert.assertTrue(exists,
                "The address with name '" + name + "' was not found in the address list");
    }
}
