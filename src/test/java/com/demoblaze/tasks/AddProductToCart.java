package com.demoblaze.tasks;

import com.demoblaze.interactions.AcceptBrowserAlert;
import com.demoblaze.userinterfaces.HomePage;
import com.demoblaze.userinterfaces.ProductDetailPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProductToCart implements Task {

    private final String productName;

    public AddProductToCart(String productName) {
        this.productName = productName;
    }

    public static AddProductToCart called(String productName) {
        return Tasks.instrumented(AddProductToCart.class, productName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.PRODUCT_LINK(productName), isClickable()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.PRODUCT_LINK(productName)),

                WaitUntil.the(ProductDetailPage.PRODUCT_TITLE, isVisible()).forNoMoreThan(20).seconds(),
                WaitUntil.the(ProductDetailPage.ADD_TO_CART_BUTTON, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(ProductDetailPage.ADD_TO_CART_BUTTON),

                AcceptBrowserAlert.now(),

                Open.url("https://www.demoblaze.com/"),
                WaitUntil.the(HomePage.PRODUCT_LINK(productName), isVisible()).forNoMoreThan(20).seconds()
        );
    }
}