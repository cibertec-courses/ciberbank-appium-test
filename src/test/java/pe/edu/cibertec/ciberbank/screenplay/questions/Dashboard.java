package pe.edu.cibertec.ciberbank.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberbank.screenplay.ui.DashboardPage;

public class Dashboard {

    public static Question<String> saludo(){
        return Text.of(DashboardPage.SALUDO).describedAs("el saludo de bienvenida");
    }

    public static Question<String> saldoPrincipal(){
        return Text.of(DashboardPage.SALDO_PRINCIPAL).describedAs("el saldo principal");
    }

}
