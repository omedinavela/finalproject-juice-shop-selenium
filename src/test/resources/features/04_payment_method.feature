#language:en
@Payments
Feature: Add payment method user
  As a user of the Juice Shop website
  I want add address into my account
  So that I can pay for my orders

  Background:
    Given the user is logged in with email "user9@test.com" and password "Pass123!"

  @payment01
  Scenario Outline: Add a new payment card with valid data
    Given the user is on the payment methods page
    When the user adds a new payment card with name "<name>", card number "<cardNumber>", expiry month "<expiryMonth>" and expiry year "<expiryYear>"
    Then the new payment card for "<name>" should be displayed in the saved payment methods list

    Examples:
      | name       | cardNumber        | expiryMonth | expiryYear |
      | Omar Test  | 4111111111111111  | 1           | 2090       |
      | Maria Test | 5555555555554444  | 12          | 2095       |