package com.demoblaze.tasks;

import com.demoblaze.interactions.AcceptBrowserAlert;
import com.demoblaze.userinterfaces.HomePage;
import com.demoblaze.userinterfaces.ProductDetailPage;
import net.serenitybdd.core.steps.UIInteractionSteps;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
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
                WaitUntil.the(HomePage.PRODUCT_LINK(productName), isClickable()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.PRODUCT_LINK(productName)),
                WaitUntil.the(ProductDetailPage.PRODUCT_TITLE, isVisible()).forNoMoreThan(20).seconds(),
                WaitUntil.the(ProductDetailPage.ADD_TO_CART_BUTTON, isClickable()).forNoMoreThan(20).seconds()
        );

        WebDriver driver = getDriver();
        WebElement addToCartButton = ProductDetailPage.ADD_TO_CART_BUTTON.resolveFor(actor);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        boolean alertAccepted = false;

        for (int i = 0; i < 2; i++) {
            try {
                addToCartButton.click();
            } catch (Exception e) {
                js.executeScript("arguments[0].scrollIntoView({block:'center'});", addToCartButton);
                js.executeScript("arguments[0].click();", addToCartButton);
            }

            try {
                actor.attemptsTo(AcceptBrowserAlert.now());
                alertAccepted = true;
                break;
            } catch (AssertionError e) {
                System.out.println("Intento " + (i + 1) + " sin alerta, reintentando click...");
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (!alertAccepted) {
            throw new AssertionError("No se encontró la alerta de confirmación.");
        }

        actor.attemptsTo(
                WaitUntil.the(HomePage.SITE_LOGO, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.SITE_LOGO)
        );
    }
}