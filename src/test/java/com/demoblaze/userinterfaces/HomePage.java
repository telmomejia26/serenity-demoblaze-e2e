package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target SITE_LOGO = Target.the("Site logo")
            .locatedBy("//a[@id='nava']");

    public static final Target CART_MENU = Target.the("Cart menu")
            .locatedBy("//a[@id='cartur']");

    public static Target PRODUCT_LINK(String productName) {
        return Target.the("Producto " + productName)
                .locatedBy("//a[@class='hrefch' and normalize-space()='" + productName + "']");
    }
}