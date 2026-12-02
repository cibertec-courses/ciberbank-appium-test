package pe.edu.cibertec.ciberbank.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberbank.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCiberBank implements Task {

    public static AbrirCiberBank enElLogin(){
        return instrumented(AbrirCiberBank.class);
    }


    @Override
    @Step("{0} abre la app Ciberbank y espera la pantalla de inicio de sesion")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.CAMPO_USUARIO, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
