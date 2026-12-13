package pe.edu.cibertec.ciberbank.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberbank.screenplay.questions.MensajeDeError;
import pe.edu.cibertec.ciberbank.screenplay.questions.Movimientos;
import pe.edu.cibertec.ciberbank.screenplay.questions.Transferencia;
import pe.edu.cibertec.ciberbank.screenplay.tasks.ConfirmarTransferencia;
import pe.edu.cibertec.ciberbank.screenplay.tasks.ElegirCuenta;
import pe.edu.cibertec.ciberbank.screenplay.tasks.ProgramarTransfernecia;
import pe.edu.cibertec.ciberbank.screenplay.tasks.Transferir;
import pe.edu.cibertec.ciberbank.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.MovimientosPage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferenciaStepDefinitions {

    @When("intenta transferir un monto de {string}")
    public void intentaTransferir(String monto){
        theActorInTheSpotlight().attemptsTo(Transferir.elMonto(monto));
    }

    @Then("deberia ver el mensaje de transferencia {string}")
    public void deberiaVerMensajeDeTransferencia(String mensaje){
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeError.deTransferencia()).isEqualToIgnoringCase(mensaje)
        );
    }

    @When("programa la transferencia para otra fecha")
    public void programaLaTransferencia(){
        theActorInTheSpotlight().attemptsTo(ProgramarTransfernecia.paraOtraFecha());
    }

    @Then("deberia ver la fecha de hoy")
    public void deberiaVerLaFechaDeHoy(){
        String hoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Transferencia.fecha()).isEqualTo(hoy)
        );
    }

    @When("elije la cuenta de origen {string}")
    public void eligeLaCuentaOrigen(String cuenta){
        theActorInTheSpotlight().attemptsTo(ElegirCuenta.deOrigen(cuenta));
    }

    @Then("deberia ver el saldo {string}")
    public void deberiaVerElSaldo(String saldo){
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Transferencia.saldoDisponible()).isEqualToIgnoringCase(saldo)
        );
    }

    @When("transfiere un monto de {string}")
    public void transfiere(String monto){
        theActorInTheSpotlight().attemptsTo(
                Transferir.elMonto(monto),
                ConfirmarTransferencia.yAceptar()
        );
    }

    @Then("deberia ver la constancia {string}")
    public void deberiaVerLaConstancia(String titulo){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.TITULO, isVisible())
                        .forNoMoreThan(10).seconds(),
                Ensure.that(Constancia.titulo()).isEqualToIgnoringCase(titulo)
        );
    }

    @When("vuelve al inicio")
    public void vuelveAlInicio(){
        theActorInTheSpotlight().attemptsTo(
                Click.on(ConstanciaPage.BOTON_IR_INICIO),
                WaitUntil.the(DashboardPage.SALDO_PRINCIPAL, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }

    @Then("revisa sus movimientos")
    public void revisaSusMovimientos(){
        theActorInTheSpotlight().attemptsTo(
                Click.on(DashboardPage.BOTON_MOVIMIENTOS),
                WaitUntil.the(MovimientosPage.MONTO_MAS_RECIENTE, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }

    @Then("el ultimo movimiento deberia ser de {string}")
    public void elUltimoMovimientoDeberiaSer(String monto){
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Movimientos.montoMasReciente()).isEqualToIgnoringCase(monto)
        );
    }



}
