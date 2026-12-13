package pe.edu.cibertec.ciberbank.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberbank.screenplay.ui.TransferenciaPage;

public class Transferencia {
    public static Question<String> fecha(){
        return Text.of(TransferenciaPage.CAMPO_FECHA).describedAs("la fecha de ejecucion");
    }

    public static Question<String> saldoDisponible(){
        return Text.of(TransferenciaPage.SALDO_DISPONIBLE).describedAs("el saldo disponible");
    }

}
