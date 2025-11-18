#language:en
@Login
Feature: Verify Login
  As a user of the Juice Shop website
  I want to login to my account
  So that I can update my personal information and place orders

  @acc01
  Scenario: Login with valid credentials
    Given the user is on the login page
    When the user logs in with email "user9@test.com" and password "Pass123!"
    And clicks the Login button
    Then the system should display the logout menu

  @acc02
  Scenario Outline: Login with invalid credentials
    Given the user is on the login page
    When the user logs in with email "<email>" and password "<password>"
    And clicks the Login button
    Then the system should display a message saying that the email or password is invalid

    Examples:
      | email              | password   |
      | mailnot@test.com   | Pass12345  |
#  @acc03
#  Escenario: Agregar Tarjeta de Crédito
#    Dado que el usuario ha iniciado sesión en su cuenta
#    Cuando el usuario accede a la sección de información de pago
#    Y agrega una nueva tarjeta de crédito con detalles válidos
#    Y guarda la nueva tarjeta
#    Entonces el sistema debe mostrar un mensaje de confirmación y la tarjeta de crédito debe estar asociada a la cuenta del usuario
#
#  @acc04
#  Escenario: Agregar Dirección de Envío
#    Dado que el usuario ha iniciado sesión en su cuenta
#    Cuando el usuario accede a la sección de direcciones de envío
#    Y agrega una nueva dirección de envío con detalles válidos
#    Y guarda la nueva dirección
#    Entonces el sistema debe mostrar un mensaje de confirmación y la dirección de envío debe estar asociada a la cuenta del usuario
#
#  @acc05
#  Escenario: Cambio de Clave
#    Dado que el usuario ha iniciado sesión en su cuenta
#    Cuando el usuario accede a la página de configuración de la cuenta
#    Y cambia su clave actual por una nueva clave segura
#    Y guarda los cambios
#    Entonces el sistema debe mostrar un mensaje de confirmación y la clave del usuario debe actualizarse correctamente
#
#  @acc06
#  Escenario: Intento de cambio de clave sin proporcionar clave actual
#    Dado que el usuario ha iniciado sesión en su cuenta
#    Cuando el usuario intenta cambiar su clave sin proporcionar la clave actual
#    Entonces el sistema debe mostrar un mensaje de error indicando que la clave actual es requerida para realizar el cambio
