package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target CART_MENU = Target.the("Cart menu")
            .locatedBy("//a[@id='cartur']");

    public static final Target HOME_MENU = Target.the("Home menu")
            .locatedBy("//a[contains(@class,'nav-link') and contains(normalize-space(.),'Home')]");

    public static Target PRODUCT_LINK(String productName) {
        return Target.the("Producto " + productName)
                .locatedBy("//a[@class='hrefch' and normalize-space()='" + productName + "']");
    }
}