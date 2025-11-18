#language: en
@OrderHistory
Feature: View order history
  As a user of the Juice Shop website
  I want to review my order history
  So that I can see my completed orders

  Background:
    Given the user is logged in with email "user9@test.com" and password "Pass123!"

  @hist01
  Scenario: View order history and capture screenshot of the last two orders
    When the user opens the order history page
    Then the order history should show at least 2 orders
    And the user takes a screenshot of the order history with the last 2 orders