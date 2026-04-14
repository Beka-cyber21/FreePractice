package page;

import drivers.BaseDriver;
import helpers.WebDriverAction;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    WebDriverAction driverAction = new WebDriverAction();

    public BasePage() {
        PageFactory.initElements(BaseDriver.getDriver(), this);
    }
}
