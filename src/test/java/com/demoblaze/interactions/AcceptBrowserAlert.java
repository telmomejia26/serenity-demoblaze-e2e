package com.demoblaze.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AcceptBrowserAlert implements Interaction {

    public static AcceptBrowserAlert ifPresent() {
        return Tasks.instrumented(AcceptBrowserAlert.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        long endTime = System.currentTimeMillis() + 8000;

        while (System.currentTimeMillis() < endTime) {
            try {
                Alert alert = driver.switchTo().alert();
                System.out.println("Alerta encontrada: " + alert.getText());
                alert.accept();
                return;
            } catch (NoAlertPresentException e) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        System.out.println("No apareció alerta, se continúa el flujo.");
    }
}