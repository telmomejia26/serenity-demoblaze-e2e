package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {

    public static final Target CART_TITLE = Target.the("Cart title")
            .locatedBy("//h2[normalize-space()='Products']");

    public static final Target PLACE_ORDER_BUTTON = Target.the("Place order button")
            .locatedBy("//button[normalize-space()='Place Order']");

    public static Target PRODUCT_IN_CART(String productName) {
        return Target.the("Producto en carrito " + productName)
                .locatedBy("//td[normalize-space()='" + productName + "']");
    }
}