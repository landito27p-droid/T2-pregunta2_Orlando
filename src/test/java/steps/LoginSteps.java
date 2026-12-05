package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;

import static org.junit.Assert.assertEquals;

public class LoginSteps {

    // Localizadores del formulario
    By usuario = By.id("username");
    By password = By.id("password");
    By botonLogin = By.id("loginBtn");
    By mensaje = By.id("message");

    @Given("que ingreso a la pagina de AcmeBank")
    public void ingresarPagina() {

        // La página ya fue abierta en GlobalSteps
        System.out.println("Pagina AcmeBank abierta");
    }

    // Ingresar usuario
    @When("ingreso el usuario {string}")
    public void ingresarUsuario(String nombre) {

        GlobalSteps.driver.findElement(usuario)
                .sendKeys(nombre);
    }

    // Ingresar contraseña
    @When("ingreso la contraseña {string}")
    public void ingresarPassword(String clave) {

        GlobalSteps.driver.findElement(password)
                .sendKeys(clave);
    }

    // Hacer clic en Login
    @When("hago clic en Login")
    public void hacerLogin() {

        GlobalSteps.driver.findElement(botonLogin)
                .click();
    }

    // Login con campos vacíos
    @When("hago clic en Login sin ingresar datos")
    public void loginVacio() {

        GlobalSteps.driver.findElement(botonLogin)
                .click();
    }

    // Validar mensaje
    @Then("deberia aparecer el mensaje {string}")
    public void validarMensaje(String esperado) {

        String resultado = GlobalSteps.driver
                .findElement(mensaje)
                .getText();

        // Validar resultado
        assertEquals(esperado, resultado);

        System.out.println("Resultado obtenido: " + resultado);

        // Capturas de cada escenario
        if (esperado.equals("Bienvenido, admin")) {

            GlobalSteps.tomarCaptura("login_exitoso.png");

        } else if (esperado.equals("Credenciales inválidas")) {

            GlobalSteps.tomarCaptura("credenciales_invalidas.png");

        } else if (esperado.equals("Todos los campos son obligatorios")) {

            GlobalSteps.tomarCaptura("campos_vacios.png");
        }
    }
}
