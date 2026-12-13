package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.MovimientosPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RevisarMovimientos implements Task {
    public static RevisarMovimientos desdeElDashboard() {
        return instrumented(RevisarMovimientos.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DashboardPage.BOTON_MOVIMIENTOS),
                WaitUntil.the(MovimientosPage.MONTO_MAS_RECIENTE, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
