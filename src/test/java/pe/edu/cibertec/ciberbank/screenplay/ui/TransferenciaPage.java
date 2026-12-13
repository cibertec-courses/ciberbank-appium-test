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

    public static final Target SWITCH_PROGRAMAR = Target.the("switch programar")
            .located(AppiumBy.id("swt_programar"));

    public static final Target CAMPO_FECHA = Target.the("campo fecha")
            .located(AppiumBy.id("inp_fecha"));

    public static final Target SELECTOR_CUENTA = Target.the("selector de cuenta de origen")
            .located(AppiumBy.id("spn_cuenta_origen"));

    public static final Target SALDO_DISPONIBLE = Target.the("saldo disponible")
            .located(AppiumBy.id("lbl_saldo_disponible"));

    public static final Target OPCION = Target.the("opcion {0}")
            .locatedBy("//*[@text='{0}' or @label='{0}']");


}
