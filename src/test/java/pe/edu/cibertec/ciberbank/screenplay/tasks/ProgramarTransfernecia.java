package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.ciberbank.screenplay.ui.TransferenciaPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ProgramarTransfernecia implements Task {
    public static ProgramarTransfernecia paraOtraFecha(){
        return instrumented(ProgramarTransfernecia.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                Click.on(TransferenciaPage.SWITCH_PROGRAMAR)
        );
    }
}
