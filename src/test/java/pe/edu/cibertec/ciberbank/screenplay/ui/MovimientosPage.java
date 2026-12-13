package pe.edu.cibertec.ciberbank.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class MovimientosPage {
    public static final Target MONTO_MAS_RECIENTE = Target.the("monto del movimiento mas reciente")
            .located(AppiumBy.id("lbl_mov_monto"));
}
