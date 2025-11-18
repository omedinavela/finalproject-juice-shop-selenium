package com.store.stepDefinitions;

import com.store.factory.HomePage;
import com.store.factory.LoginPage;
import com.store.util.Base;
import io.cucumber.java.en.Given;

public class CommonSteps extends Base {
    HomePage homePage = new HomePage(returnDriver());
    LoginPage loginPage = new LoginPage(returnDriver());

    // ========== BACKGROUND ==========
    @Given("the user is logged in with email {string} and password {string}")
    public void the_user_is_logged_in_with_email_and_password(String email, String password) {
        homePage.goToLoginPage();
        loginPage.fillOutLoginForm(email, password);
        loginPage.submitLogin();
    }
}
