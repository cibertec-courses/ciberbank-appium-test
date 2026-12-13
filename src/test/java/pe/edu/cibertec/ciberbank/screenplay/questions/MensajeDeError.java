package pe.edu.cibertec.ciberbank.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberbank.screenplay.ui.LoginPage;
import pe.edu.cibertec.ciberbank.screenplay.ui.TransferenciaPage;

public class MensajeDeError {

    public static Question<String> delUsuario(){
        return Text.of(LoginPage.ERROR_USUARIO).describedAs("el error del campo usuario");
    }

    public static Question<String> deLaClave(){
        return  Text.of(LoginPage.ERROR_CLAVE).describedAs("el error del campo contraseña");
    }

    public static Question<String> deLogin(){
        return Text.of(LoginPage.ERROR_LOGIN).describedAs("el mensaje de inicio de sesion");
    }

    public static Question<String> deTransferencia(){
        return Text.of(TransferenciaPage.ERROR_TRANSFERENCIA).describedAs("el mensaje de transferencia");
    }

}
