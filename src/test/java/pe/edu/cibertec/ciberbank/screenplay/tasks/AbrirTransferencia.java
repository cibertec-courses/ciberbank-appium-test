package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.TransferenciaPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirTransferencia implements Task {

    public static AbrirTransferencia desdeElDashboard(){
        return  instrumented(AbrirTransferencia.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DashboardPage.BOTON_TRANSFERIR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(DashboardPage.BOTON_TRANSFERIR),
                WaitUntil.the(TransferenciaPage.CAMPO_MONTO, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
