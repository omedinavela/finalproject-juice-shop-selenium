#language:en
@Checkout
Feature: Create order
  As a user of the Juice Shop website
  I want to make a purchase
  So that I get the products I need

  Background:
    Given the user is logged in with email "user9@test.com" and password "Pass123!"

  @chec01
  Scenario: Buy three products
    Given the user is on the list products page
    When the user adds the following products to the basket using the search bar:
      | apple    |
      | banana   |
      | t-shirt  |
    And the user opens the basket page
    And the user starts the checkout process
    And the user selects the second saved address
    And the user selects the standar delivery
    And the user selects the first saved payment method
    And the user confirms the order
    Then an order confirmation message should be displayed

  @chec02
  Scenario: Buy two random products from the catalog
    Given the user is on the list products page
    When the user adds 2 random products from the catalog to the basket
    And the user opens the basket page
    And the user starts the checkout process
    And the user selects the second saved address
    And the user selects the standar delivery
    And the user selects the first saved payment method
    And the user confirms the order
    Then an order confirmation message should be displayed


#  @chec03
#  Escenario: Manejo de stock insuficiente
#    Dado que el usuario está en la página de producto "Zapatos"
#    Y el stock de "Zapatos" es cero
#    Cuando el usuario intenta agregar "Zapatos" al carrito
#    Entonces el usuario debe recibir un mensaje de "Producto agotado"
#
#  @chec04
#  Escenario: Cupón de descuento
#    Dado que el usuario ha agregado productos al carrito
#    Y el usuario tiene un cupón de descuento válido
#    Cuando el usuario aplica el cupón
#    Entonces el total del carrito debe actualizarse con el descuento aplicado
#
#  @chec05
#  Esquema del escenario: : Verificación de historial de pedidos
#    Dado que el usuario ha realizado pedidos anteriormente
#    Cuando el usuario accede al historial de pedidos
#    Entonces el usuario debe ver la lista de sus pedidos anteriores con detalles
#    Ejemplos:
#    | IdOrden |
#    | 00011   |
