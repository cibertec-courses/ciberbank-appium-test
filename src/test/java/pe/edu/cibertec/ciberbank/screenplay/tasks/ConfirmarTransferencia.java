package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.ui.ConfirmacionPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.ConstanciaPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ConfirmarTransferencia implements Task {

    public static ConfirmarTransferencia yAceptar(){
        return  instrumented(ConfirmarTransferencia.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ConfirmacionPage.BOTON_CONFIRMAR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(ConfirmacionPage.BOTON_CONFIRMAR),
                WaitUntil.the(ConfirmacionPage.ACEPTAR_DIALOGO, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(ConfirmacionPage.ACEPTAR_DIALOGO),
                WaitUntil.the(ConstanciaPage.TITULO, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
