package pe.edu.cibertec.ciberbank.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberbank.screenplay.ui.ConstanciaPage;

public class Constancia {

    public static Question<String> titulo(){
        return Text.of(ConstanciaPage.TITULO).describedAs("ël titulo de la constancia");
    }

}
