package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConfirmacionPage {

    public static final Target BOTON_CONFIRMAR = Target.the("boton Confirmar")
            .located(AppiumBy.id("btn_confirmar"));

    public static final Target ACEPTAR_DIALOGO = Target.the("boton Aceptar del dialogo")
            .locatedBy("//*[@resource-id='android:id/button1' or @label='Aceptar']");

}
