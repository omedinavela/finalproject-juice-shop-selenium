#language:en
@Address
Feature: Add address user
  As a user of the Juice Shop website
  I want add address into my account
  So that I can have delivery addresses for my orders

  Background:
    Given the user is logged in with email "user9@test.com" and password "Pass123!"

  @address01
  Scenario Outline: Add a new delivery address with valid data
    Given the user is on the address page
    When the user adds a new address with country "<country>", name "<name>", mobile "<mobile>", zip code "<zipCode>", address "<address>", city "<city>" and state "<state>"
    Then the new address "<name>" should be displayed in the address list

    Examples:
      | country | name        | mobile      | zipCode | address          | city        | state |
      | Peru    | Omar Test   | 999999999   | 15001   | Av. Demo 123     | Lima        | Lima  |
      | Peru    | Maria Test  | 988888888   | 15076   | Jr. Automation 5 | San Isidro  | Lima  |