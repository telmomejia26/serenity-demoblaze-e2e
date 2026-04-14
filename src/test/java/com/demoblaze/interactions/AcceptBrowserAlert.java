package com.demoblaze.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AcceptBrowserAlert implements Interaction {

    public static AcceptBrowserAlert now() {
        return Tasks.instrumented(AcceptBrowserAlert.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        long end = System.currentTimeMillis() + 15000;

        while (System.currentTimeMillis() < end) {
            try {
                Alert alert = driver.switchTo().alert();
                System.out.println("ALERTA DETECTADA: " + alert.getText());
                alert.accept();
                return;
            } catch (NoAlertPresentException e) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(ex);
                }
            }
        }

        throw new AssertionError("No se encontró la alerta de confirmación.");
    }
}