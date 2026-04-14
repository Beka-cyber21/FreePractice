package helpers;

import drivers.BaseDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebDriverAction {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public WebDriverAction() {
        this.driver = BaseDriver.getDriver();
        this.wait = new WebDriverWait(BaseDriver.getDriver(), Duration.ofSeconds(10));
        this.actions = new Actions(BaseDriver.getDriver());
    }

    public WebElement waitToBeVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitToBeClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public WebDriverAction waitToBe(WebElement locator) {
        waitToBeVisible(locator);
        waitToBeClickable(locator);
        System.out.println("Waiting for element to be clickable adn visible");
        return this;
    }

    public WebDriverAction click(WebElement element) {
        waitToBe(element);
        System.out.println("Click on:" + element.getText());
        actions.moveToElement(element).click().perform();
        return this;
    }

    public WebDriverAction rightClick(WebElement element) {
        waitToBe(element);
        System.out.println("Right click on:" + element.getText());
        actions.moveToElement(element).contextClick().perform();
        return this;
    }

    public WebDriverAction doubleClick(WebElement element) {
        waitToBe(element);
        System.out.println("Double-click on:" + element.getText());
        actions.moveToElement(element).doubleClick().perform();
        return this;
    }

    public WebDriverAction sendKeys(WebElement element, String value) {
        waitToBe(element);
        System.out.println("Send keys on:" + element.getText());
        actions.moveToElement(element).sendKeys(value).perform();
        return this;
    }

}
