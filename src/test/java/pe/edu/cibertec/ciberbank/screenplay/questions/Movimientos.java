package pe.edu.cibertec.ciberbank.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberbank.screenplay.ui.MovimientosPage;

public class Movimientos {
    public static Question<String> montoMasReciente(){
        return Text.of(MovimientosPage.MONTO_MAS_RECIENTE).describedAs("el monto del ultimo movimiento");
    }
}
