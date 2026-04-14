package com.demoblaze.questions;

import com.demoblaze.userinterfaces.PurchaseModal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PurchaseWasSuccessful implements Question<Boolean> {

    public static PurchaseWasSuccessful confirmed() {
        return new PurchaseWasSuccessful();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(PurchaseModal.SUCCESS_TITLE, isVisible()).forNoMoreThan(15).seconds(),
                WaitUntil.the(PurchaseModal.SUCCESS_MESSAGE, isVisible()).forNoMoreThan(15).seconds()
        );

        String message = Text.of(PurchaseModal.SUCCESS_MESSAGE).answeredBy(actor);
        return message.contains("Id:") && message.contains("Amount:") && message.contains("Card Number:") && message.contains("Date:");
    }
}
