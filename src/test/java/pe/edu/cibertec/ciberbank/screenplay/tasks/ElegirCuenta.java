package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.ui.TransferenciaPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElegirCuenta implements Task {
    private final String cuenta;

    public ElegirCuenta (String cuenta){
        this.cuenta=cuenta;
    }

    public static  ElegirCuenta deOrigen(String cuenta){
        return instrumented(ElegirCuenta.class, cuenta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                Click.on(TransferenciaPage.SELECTOR_CUENTA),
                WaitUntil.the(TransferenciaPage.OPCION.of(cuenta), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(TransferenciaPage.OPCION.of(cuenta))
        );
    }
}
