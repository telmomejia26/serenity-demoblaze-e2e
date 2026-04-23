package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.CartPage;
import com.demoblaze.userinterfaces.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ViewCart implements Task {

    public static ViewCart page() {
        return Tasks.instrumented(ViewCart.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.CART_MENU, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.CART_MENU),
                WaitUntil.the(CartPage.CART_TITLE, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}