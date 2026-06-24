package com.latam.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class VuelosPage extends PageObject {

    @FindBy(id = "fsb-origin--text-field")
    WebElementFacade txtOrigen;

    @FindBy(id = "fsb-destination--text-field")
    WebElementFacade txtDestino;

    // =========================
    // ORIGEN
    // =========================
    public void ingresarOrigen(String origen) {

        txtOrigen.waitUntilVisible();
        txtOrigen.click();
        txtOrigen.clear();

        txtOrigen.type(origen);

        seleccionarCiudad(origen);
    }

    // =========================
    // DESTINO
    // =========================
    public void ingresarDestino(String destino) {

        txtDestino.waitUntilVisible();
        txtDestino.click();
        txtDestino.clear();

        txtDestino.type(destino);

        seleccionarCiudad(destino);
    }

    // =========================
    // SELECTOR ÚNICO (SIN DUPLICADOS)
    // =========================
    private void seleccionarCiudad(String ciudad) {

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));

        By opcionLocator = By.xpath(
                "//*[contains(.,'" + ciudad + "')]"
        );

        WebElement opcion = wait.until(
                ExpectedConditions.visibilityOfElementLocated(opcionLocator)
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(opcionLocator));
            opcion.click();

        } catch (Exception e) {
            // 🔥 FALLBACK REAL (LATAM NECESARIO)
            ((JavascriptExecutor) getDriver())
                    .executeScript("arguments[0].click();", opcion);
        }
    }
    }
}