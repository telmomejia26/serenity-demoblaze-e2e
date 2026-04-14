package com.demoblaze.questions;

import com.demoblaze.userinterfaces.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CartContainsProduct implements Question<Boolean> {

    private final String productName;

    public CartContainsProduct(String productName) {
        this.productName = productName;
    }

    public static CartContainsProduct named(String productName) {
        return new CartContainsProduct(productName);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return CartPage.PRODUCT_IN_CART(productName).resolveFor(actor).isVisible();
    }
}