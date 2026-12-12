package pe.edu.cibertec.ciberbank.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OcultarTeclado implements Interaction {

    public static OcultarTeclado siEstaVisible(){
        return instrumented(OcultarTeclado.class);
    }


    @Override
    @Step("{0} ocutlar el teclado")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        WebDriver driver = facade.getProxiedDriver();

        if (driver instanceof AndroidDriver android){
            if(android.isKeyboardShown()){
                android.hideKeyboard();
            }
        }else{
            driver.findElements(AppiumBy.id("btn_listo")).stream()
                    .findFirst()
                    .ifPresent(WebElement::click);
        }



    }
}
