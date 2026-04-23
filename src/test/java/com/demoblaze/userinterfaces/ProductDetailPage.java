package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ProductDetailPage {

    public static final Target PRODUCT_TITLE = Target.the("Product title")
            .locatedBy("//h2[@class='name']");

    public static final Target ADD_TO_CART_BUTTON = Target.the("Add to cart button")
            .locatedBy("//a[normalize-space()='Add to cart']");
}