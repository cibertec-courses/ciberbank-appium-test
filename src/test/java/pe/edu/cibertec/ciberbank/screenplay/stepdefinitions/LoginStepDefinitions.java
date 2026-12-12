package pe.edu.cibertec.ciberbank.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.questions.Dashboard;
import pe.edu.cibertec.ciberbank.screenplay.questions.MensajeDeError;
import pe.edu.cibertec.ciberbank.screenplay.tasks.AbrirCiberBank;
import pe.edu.cibertec.ciberbank.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberbank.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Given("que {actor} abre la app CiberBank")
    public void abreLaApp(Actor actor) {
        actor.attemptsTo(AbrirCiberBank.enElLogin());
    }

    @When("inicia sesion con usuario {string} y contrasenia {string}")
    public void iniciaSesion(String usuario, String contrasenia) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.con(usuario, contrasenia));
    }

    @Then("deberia ver el saludo {string}")
    public void deberiaVerSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DashboardPage.SALUDO, isVisible())
                        .forNoMoreThan(10).seconds(),
                Ensure.that(Dashboard.saludo()).isEqualTo(saludo)
        );
    }

    @Then("su saldo principal deberia ser de {string}")
    public void suSaldoDeberiaSer(String saldo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Dashboard.saldoPrincipal()).isEqualTo(saldo)
        );
    }

    @Then("deberia ver el mensaje {string}")
    public void deberiaVerMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeError.deLogin()).isEqualToIgnoringCase(mensaje)
        );
    }

    @Then("deberia ver el error de usuario {string}")
    public void deberiaVerErrorDeUsuario(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeError.delUsuario()).isEqualToIgnoringCase(mensaje)
        );
    }

    @Then("deberia ver el error de contrasenia {string}")
    public void deberiaVerErrorDeClave(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeError.deLaClave()).isEqualToIgnoringCase(mensaje)
        );
    }

    @Then("deberia seguir en la pantall de inicio de sesion")
    public void deberiaSeguirEnElLogin(){
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginPage.BOTON_INGRESAR).isDisplayed()
        );
    }

}
