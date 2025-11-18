
package com.store.stepDefinitions;

import static org.testng.Assert.assertTrue;

import java.util.Locale;

import com.github.javafaker.Faker;
import com.store.factory.HomePage;
import com.store.factory.LoginPage;
import com.store.factory.RegisterPage;
import com.store.util.Base;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.testng.Assert;

public class RegisterSteps extends Base {

	HomePage home = new HomePage(returnDriver());
	LoginPage login = new LoginPage(returnDriver());
	RegisterPage register = new RegisterPage(returnDriver());

	Faker fake = new Faker(new Locale("en-US"));

	/*
        @Cuando("el usuario completa la información válida")
        public void el_usuario_completa_la_información_válida() {
            String pass = fake.internet().password();
            String email = fake.internet().emailAddress();
            account.fillOutRegisterForm(fake.name().firstName(), fake.name().lastName(), email, pass, pass);
            System.out.println("Account has been created with Email:" + email + " and Password: " + pass);
        }

        @Cuando("el usuario hace clic en el boton de registrar")
        public void el_usuario_hace_clic_en_el_boton_de_registrar() {
            account.sendDataForNewAccount();
        }

        @Entonces("el sistema debe mostrarle mensaje de registro exitoso")
        public void el_sistema_debe_mostrarle_mensaje_de_registro_exitoso() {
            assertTrue(account.getMessage().contains("Your registration completed"));
        }*/
	@Given("the user is on the registration page")
	public void the_user_is_on_the_registration_page() {
		home.goToLoginPage();
		login.goToRegisterPage();
	}
	@When("the user registers with email {string}, password {string}, security question {string} and answer {string}")
	public void the_user_registers_with_email_password_repeat_password_security_question_mother_s_maiden_name_and_answer(String email, String password, String securityQuestion, String answer) {

		register.fillOutRegisterForm(email,password,securityQuestion,answer);
		//System.out.println("Account has been created with Email:" + email + " and Password: " + pass);
	}
	@When("the user clicks the Register button")
	public void the_user_clicks_the_register_button() {
		register.submitRegister();
	}
	@Then("the system should display a successful registration message")
	public void the_system_should_display_a_successful_registration_message() {
		//String expected = "Registration completed successfully.You can now log in.";
		String actual   = register.getSuccessRegistrationMessage();

		//Assert.assertEquals(actual,expected, "The success message is incorrect");
		// Versión un poco más flexible
		Assert.assertTrue(actual.contains("Registration completed successfully"), "Expected success message but was: [" + actual + "]");
	}

}
