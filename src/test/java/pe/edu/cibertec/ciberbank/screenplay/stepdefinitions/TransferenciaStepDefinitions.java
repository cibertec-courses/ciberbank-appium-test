package pe.edu.cibertec.ciberbank.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberbank.screenplay.questions.MensajeDeError;
import pe.edu.cibertec.ciberbank.screenplay.tasks.Transferir;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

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

}
