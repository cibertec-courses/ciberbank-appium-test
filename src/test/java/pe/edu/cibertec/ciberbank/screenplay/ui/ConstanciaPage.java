package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConstanciaPage {

    public static final Target TITULO = Target.the("titulo de la constancia")
            .located(AppiumBy.id("lbl_operacion_exitosa"));

    public static final Target BOTON_IR_INICIO = Target.the("boton Ir al inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
}
