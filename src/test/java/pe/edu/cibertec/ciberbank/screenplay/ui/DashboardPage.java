package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DashboardPage {

    private static final String ID = "edu.pe.cibertec.ciberbank:id/";

    public static final Target SALUDO = Target.the("saludo de bienvenida")
            .located(AppiumBy.id(ID + "lbl_bienvenida"));

    public static  final Target SALDO_PRINCIPAL = Target.the("saldo principal")
            .located(AppiumBy.id(ID + "lbl_saldo_principal"));

    public static final Target BOTON_TRANSFERIR = Target.the("boton transferir")
            .located(AppiumBy.id(ID + "btn_transferir"));

}
