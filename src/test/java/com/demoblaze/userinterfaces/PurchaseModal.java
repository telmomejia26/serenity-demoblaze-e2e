package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PurchaseModal {

    public static final Target NAME = Target.the("name field").located(By.id("name"));
    public static final Target COUNTRY = Target.the("country field").located(By.id("country"));
    public static final Target CITY = Target.the("city field").located(By.id("city"));
    public static final Target CARD = Target.the("card field").located(By.id("card"));
    public static final Target MONTH = Target.the("month field").located(By.id("month"));
    public static final Target YEAR = Target.the("year field").located(By.id("year"));
    public static final Target PURCHASE = Target.the("purchase button")
            .locatedBy("//button[normalize-space()='Purchase']");
    public static final Target SUCCESS_TITLE = Target.the("success title")
            .locatedBy("//h2[normalize-space()='Thank you for your purchase!']");
    public static final Target SUCCESS_MESSAGE = Target.the("success message")
            .located(By.cssSelector("div.sweet-alert.showSweetAlert.visible p"));
    public static final Target OK_BUTTON = Target.the("confirmation ok button")
            .locatedBy("//button[normalize-space()='OK']");
}
