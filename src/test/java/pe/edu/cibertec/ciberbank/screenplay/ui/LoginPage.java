package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target CAMPO_USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id("inp_usuario"));
    public static final Target CAMPO_CLAVE = Target.the("campo contraseña")
            .located(AppiumBy.id("inp_clave"));
    public static final Target BOTON_INGRESAR = Target.the("boton Ingresar")
            .located(AppiumBy.id("btn_ingresar"));
    public static final Target ERROR_USUARIO = Target.the("error de usuario")
            .located(AppiumBy.id("err_usuario"));
    public static final Target ERROR_CLAVE = Target.the("error de contraseña")
            .located(AppiumBy.id("err_clave"));
    public static final Target ERROR_LOGIN = Target.the("error de inicio de sesion")
            .located(AppiumBy.id("err_login"));

}
