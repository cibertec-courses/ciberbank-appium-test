package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    private static final String ID = "edu.pe.cibertec.ciberbank:id/";

    public static final Target CAMPO_USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id(ID + "btn_ingresar"));


}
