package com.store.stepDefinitions;

import com.store.factory.HomePage;
import com.store.factory.ListProductPage;
import com.store.util.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class ListProductSteps extends Base {
    HomePage homePage = new HomePage(returnDriver());
    ListProductPage listProductPage = new ListProductPage(returnDriver());

    @Given("the user is on the list products page")
    public void the_user_is_on_the_list_products_page() {
        homePage.goToSearchProductsPage();
    }
    @When("the user adds the following products to the basket using the search bar:")
    public void the_user_adds_the_following_products_to_the_basket_using_the_search_bar(io.cucumber.datatable.DataTable dataTable) {
        List<String> products = dataTable.asList(String.class);

        for (String product : products) {
            // 1) Buscar el producto

            homePage.searchFor(product);

            // 2) Verificar que haya al menos un resultado
            Assert.assertTrue(
                    listProductPage.hasAtLeastOneResult(),
                    "No results found for product: " + product
            );

            // 3) Hacer clic en el primer "Add to Basket"
            listProductPage.clickFirstAddToBasket();
        }
    }
    @When("the user opens the basket page")
    public void the_user_opens_the_basket_page() {
        homePage.goToBasketPage();
    }
    @When("the user adds {int} random products from the catalog to the basket")
    public void the_user_adds_random_products_from_the_catalog_to_the_basket(int quantity) {

        // 1) Ver cuántos productos hay en el catálogo
        int totalProducts = listProductPage.getProductCount();
        Assert.assertTrue(
                totalProducts >= quantity,
                "Not enough products in catalog. Needed: " + quantity + ", found: " + totalProducts
        );

        // 2) Crear una lista de índices [0, 1, 2, ..., totalProducts-1]
        List<Integer> indices = new ArrayList<>();
        IntStream.range(0, totalProducts).forEach(indices::add);

        // 3) Mezclarlos para que queden en orden aleatorio
        Collections.shuffle(indices);

        // 4) Tomar los primeros N índices y hacer click en "Add to Basket"
        for (int i = 0; i < quantity; i++) {
            int idx = indices.get(i);
            listProductPage.clickAddToBasketByIndex(idx);
        }
    }
}
