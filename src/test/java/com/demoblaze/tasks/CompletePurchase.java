package com.demoblaze.tasks;

import com.demoblaze.models.PurchaseData;
import com.demoblaze.userinterfaces.CartPage;
import com.demoblaze.userinterfaces.PurchaseModal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletePurchase implements Task {

    private final PurchaseData purchaseData;

    public CompletePurchase(PurchaseData purchaseData) {
        this.purchaseData = purchaseData;
    }

    public static CompletePurchase withData(PurchaseData purchaseData) {
        return Tasks.instrumented(CompletePurchase.class, purchaseData);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.PLACE_ORDER_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                Click.on(CartPage.PLACE_ORDER_BUTTON),
                WaitUntil.the(PurchaseModal.NAME, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(purchaseData.getNombre()).into(PurchaseModal.NAME),
                Enter.theValue(purchaseData.getPais()).into(PurchaseModal.COUNTRY),
                Enter.theValue(purchaseData.getCiudad()).into(PurchaseModal.CITY),
                Enter.theValue(purchaseData.getTarjeta()).into(PurchaseModal.CARD),
                Enter.theValue(purchaseData.getMes()).into(PurchaseModal.MONTH),
                Enter.theValue(purchaseData.getAnio()).into(PurchaseModal.YEAR),
                Click.on(PurchaseModal.PURCHASE)
        );
    }
}
