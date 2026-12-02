package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    private static final String ID = "edu.pe.cibertec.ciberbank:id/";

    public static final Target CAMPO_USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id(ID + "inp_usuario"));
    public static final Target CAMPO_CLAVE = Target.the("campo contraseña")
            .located(AppiumBy.id(ID + "inp_clave"));
    public static final Target BOTON_INGRESAR = Target.the("boton Ingresar")
            .located(AppiumBy.id(ID + "btn_ingresar"));
    public static final Target ERROR_USUARIO = Target.the("error de usuario")
            .located(AppiumBy.id(ID + "err_usuario"));
    public static final Target ERROR_CLAVE = Target.the("error de contraseña")
            .located(AppiumBy.id(ID + "err_clave"));
    public static final Target ERROR_LOGIN = Target.the("error de inicio de sesion")
            .located(AppiumBy.id(ID + "err_login"));

}
