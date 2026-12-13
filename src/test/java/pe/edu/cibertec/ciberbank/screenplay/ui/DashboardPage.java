package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DashboardPage {
    
    public static final Target SALUDO = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static  final Target SALDO_PRINCIPAL = Target.the("saldo principal")
            .located(AppiumBy.id("lbl_saldo_principal"));

    public static final Target BOTON_TRANSFERIR = Target.the("boton transferir")
            .located(AppiumBy.id("btn_transferir"));

    public static final Target BOTON_MOVIMIENTOS = Target.the("boton movimientos")
            .located(AppiumBy.id("btn_movimientos"));

}
