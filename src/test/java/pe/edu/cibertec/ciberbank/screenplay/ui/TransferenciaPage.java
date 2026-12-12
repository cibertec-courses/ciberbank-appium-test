package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class TransferenciaPage {
    public static final Target CAMPO_MONTO = Target.the("campo monto")
            .located(AppiumBy.id("inp_monto"));

    public static  final Target BOTON_CONTINUAR = Target.the("boton Continuar")
            .located(AppiumBy.id("btn_continuar"));

    public static  final Target ERROR_TRANSFERENCIA = Target.the("error de tranferencia")
            .located(AppiumBy.id("err_transferencia"));

}
