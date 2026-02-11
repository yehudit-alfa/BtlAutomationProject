package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        PageFactory.initElements(driver, this);
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    // בבית היה לי טיקט צף שך הסינון שלי שהפריע לדפדפן ולכן
    // -טיפול באלמנטים צפים שמסתירים קליקים
    protected void closeFloatingElementsIfExist() {
        try {
            List<WebElement> overlays = driver.findElements(
                    By.cssSelector("div[class*='etrogezratnashim']")
            );
            if (!overlays.isEmpty()) {
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].style.display='none';", overlays.get(0));
            }
        } catch (Exception ignored) {}
    }

    protected void hoverOnElement(WebElement element) {
        new Actions(driver).moveToElement(element).perform();
    }
}
