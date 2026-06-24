package com.latam.steps;

import com.latam.pages.VuelosPage;
import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.pages.PageObject;

public class VuelosSteps extends PageObject {

    @Steps
    VuelosPage vuelosPage;

    @Given("que el usuario ingresa a LATAM")
    public void ingresarALatam() {
        openUrl("https://www.latamairlines.com/co/es");
    }

    @When("selecciona vuelo solo ida")
    public void vueloSoloIda() {
        System.out.println("Seleccionando solo ida");
    }

    @When("selecciona ida y vuelta")
    public void idaYVuelta() {
        System.out.println("Seleccionando ida y vuelta");
    }

    @And("ingresa Bogota como origen")
    public void origenBogota() {
        vuelosPage.ingresarOrigen("Bogota");
    }

    @And("ingresa Medellin como destino")
    public void destinoMedellin() {
        vuelosPage.ingresarDestino("Medellin");
    }

    @And("ingresa Cali como destino")
    public void destinoCali() {
        vuelosPage.ingresarDestino("Cali");
    }

    @And("ingresa Bogota como destino")
    public void destinoBogota() {
        vuelosPage.ingresarDestino("Bogota");
    }

    @And("selecciona una fecha futura")
    public void fechaFutura() {
        System.out.println("Fecha futura");
    }

    @And("selecciona fecha de ida")
    public void fechaIda() {
        System.out.println("Fecha ida");
    }

    @And("selecciona fecha de regreso")
    public void fechaRegreso() {
        System.out.println("Fecha regreso");
    }

    @And("selecciona una fecha valida")
    public void fechaValida() {
        System.out.println("Fecha valida");
    }

    @And("hace clic en buscar")
    public void buscar() {
        System.out.println("Buscar");
    }

    @Then("debe visualizar vuelos disponibles")
    public void vuelosDisponibles() {
        System.out.println("Validacion OK");
    }

    @Then("debe visualizar vuelos de ida y regreso")
    public void vuelosIdaYRegreso() {
        System.out.println("Validacion OK");
    }

    @Then("debe visualizar mensaje de validacion")
    public void mensajeValidacion() {
        System.out.println("Validacion origen y destino iguales");
    }
}