package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.DashboardPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VolverAlInicio implements Task {
    public static VolverAlInicio desdeLaConsntancia(){
        return instrumented(VolverAlInicio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ConstanciaPage.BOTON_IR_INICIO),
                WaitUntil.the(DashboardPage.SALDO_PRINCIPAL, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
