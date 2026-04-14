package com.demoblaze.stepdefinitions;

import com.demoblaze.models.PurchaseData;
import com.demoblaze.questions.CartContainsProduct;
import com.demoblaze.questions.PurchaseWasSuccessful;
import com.demoblaze.tasks.AddProductToCart;
import com.demoblaze.tasks.CompletePurchase;
import com.demoblaze.tasks.OpenDemoblazeHomePage;
import com.demoblaze.tasks.ViewCart;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.thucydides.core.annotations.Managed;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.is;

public class CompraDemoblazeStepDefinitions {

@Managed(driver = "chrome")
WebDriver hisBrowser;

    private final List<String> productosAgregados = new ArrayList<>();

    @Before
    public void prepareStage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Comprador").can(net.serenitybdd.screenplay.abilities.BrowseTheWeb.with(hisBrowser));
        productosAgregados.clear();
    }

    @Dado("que el usuario ingresa a la tienda Demoblaze")
    public void queElUsuarioIngresaALaTiendaDemoblaze() {
        OnStage.theActorInTheSpotlight().attemptsTo(OpenDemoblazeHomePage.onBrowser());
    }

    @Cuando("agrega los productos al carrito")
    public void agregaLosProductosAlCarrito(DataTable dataTable) {
        List<Map<String, String>> productos = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> producto : productos) {
            String nombreProducto = producto.get("producto");
            productosAgregados.add(nombreProducto);
            OnStage.theActorInTheSpotlight().attemptsTo(AddProductToCart.called(nombreProducto));
        }
    }

    @Y("visualiza el carrito")
    public void visualizaElCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(ViewCart.page());
        for (String producto : productosAgregados) {
            OnStage.theActorInTheSpotlight().should(
                    seeThat(CartContainsProduct.named(producto), is(true))
            );
        }
    }

    @Y("completa el formulario de compra con los datos")
    public void completaElFormularioDeCompraConLosDatos(DataTable dataTable) {
        Map<String, String> datos = dataTable.asMaps(String.class, String.class).get(0);
        PurchaseData purchaseData = new PurchaseData(
                datos.get("nombre"),
                datos.get("pais"),
                datos.get("ciudad"),
                datos.get("tarjeta"),
                datos.get("mes"),
                datos.get("anio")
        );

        OnStage.theActorInTheSpotlight().attemptsTo(CompletePurchase.withData(purchaseData));
    }

    @Entonces("la compra debe finalizar exitosamente")
    public void laCompraDebeFinalizarExitosamente() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(PurchaseWasSuccessful.confirmed(), is(true))
        );
    }
}
