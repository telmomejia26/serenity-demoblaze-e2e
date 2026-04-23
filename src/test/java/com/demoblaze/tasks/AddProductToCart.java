package com.demoblaze.tasks;

import com.demoblaze.interactions.AcceptBrowserAlert;
import com.demoblaze.userinterfaces.HomePage;
import com.demoblaze.userinterfaces.ProductDetailPage;
import net.serenitybdd.core.steps.UIInteractionSteps;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProductToCart extends UIInteractionSteps implements Task {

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
                WaitUntil.the(HomePage.PRODUCT_LINK(productName), isVisible()).forNoMoreThan(20).seconds()
        );

        WebElement product = HomePage.PRODUCT_LINK(productName).resolveFor(actor);
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", product);

        actor.attemptsTo(
                WaitUntil.the(ProductDetailPage.PRODUCT_TITLE, isVisible()).forNoMoreThan(20).seconds(),
                WaitUntil.the(ProductDetailPage.ADD_TO_CART_BUTTON, isVisible()).forNoMoreThan(20).seconds()
        );

        WebElement addToCart = ProductDetailPage.ADD_TO_CART_BUTTON.resolveFor(actor);
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", addToCart);

        actor.attemptsTo(
                AcceptBrowserAlert.ifPresent(),
                Open.url("https://www.demoblaze.com/")
        );
    }
}