package com.store.stepDefinitions;

import java.util.Locale;

import com.github.javafaker.Faker;
import com.store.factory.HomePage;
import com.store.factory.LoginPage;
import com.store.util.Base;

import io.cucumber.java.ast.Cuando;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.testng.Assert;

public class LoginSteps extends Base {

	/*LoginPage loginPage = new LoginPage(returnDriver());
	Faker fake = new Faker(new Locale("en-US"));

	@Dado("que el usuario esta en la pagina de login")
	public void que_el_usuario_esta_en_la_pagina_de_login() {
		loginPage.navigateToLoginPage();
	}

	@Cuando("el usario ingresa sus credencuales")
	public void el_usario_ingresa_sus_credencuales() {
		// loginPage.setEmail(fake.internet().emailAddress());
		// loginPage.setPassword(fake.internet().password());
		loginPage.setEmail("lruiz@gmail.com");
		loginPage.setPassword("password");
	}

	@Cuando("hace click en el botón de Log in")
	public void hace_click_en_el_botón_de_log_in() {
		loginPage.doLogin();
	}

	@Entonces("el sistema deberia mostrarle el menu de log out")
	public void el_sistema_deberia_mostrarle_el_menu_de_log_out() {
		loginPage.isDashboardPageDisplayed();
	}
*/
    HomePage home = new HomePage(returnDriver());
    LoginPage login = new LoginPage(returnDriver());

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        home.goToLoginPage();
    }
    @When("the user logs in with email {string} and password {string}")
    public void the_user_logs_in_with_email_and_password(String email, String password) {
        login.fillOutLoginForm(email,password);
    }
    @When("clicks the Login button")
    public void clicks_the_login_button() {
        login.submitLogin();
    }
    @Then("the system should display the logout menu")
    public void the_system_should_display_the_logout_menu() {
        boolean visible = home.isLogoutMenuDisplayed();
        Assert.assertTrue(visible, "Logout menu was not displayed");
    }

    @Then("the system should display a message saying that the email or password is invalid")
    public void the_system_should_display_a_message_saying_that_the_email_or_password_is_invalid() {
        String expected = "Invalid email or password.";
        String actual   = login.getLoginErrorMessage();

        System.out.println(">>> Login error message: [" + actual + "]");

        Assert.assertEquals(actual, expected,"Unexpected login error message");
    }
}
