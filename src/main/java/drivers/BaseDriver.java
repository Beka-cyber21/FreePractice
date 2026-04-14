package drivers;

import configuration.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseDriver {
    private BaseDriver() {
    }

    static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            switch (ConfigReader.getProperty("browser").toLowerCase()) {
                case "chrome":
                    driver = ChromeWebDriver.loadWebDriver();
                    break;
                case "firefox":
                    driver = FireFoxWebDriver.loadWebDriver();
                    break;
                case "safari":
                    driver = SafariWebDriver.loadWebDriver();
                    break;
                case "edge":
                    driver = EdgeWebDriver.loadWebDriver();
                    break;
                    default:
                        throw new IllegalArgumentException(("Не валидное значение данных")+
                                ConfigReader.getProperty("browser"));
            }
        }
        return driver;
    }
}
