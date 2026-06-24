package com.latam.steps;

import net.serenitybdd.core.pages.PageObject;
import io.cucumber.java.en.Given;

public class LoginSteps extends PageObject {

    @Given("abro LATAM")
    public void abrir_latam() {

        openUrl("https://www.latamairlines.com/co/es");

        System.out.println("LATAM abierta correctamente");
    }
}



