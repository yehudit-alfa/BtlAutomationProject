package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UnemploymentEntryPage extends BasePage {

    public UnemploymentEntryPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//strong[text()='למחשבוני דמי אבטלה']")
    private WebElement unemploymentCalculatorsLink;

    public UnemploymentCalculatorPage openUnemploymentCalculators() {
        wait.until(ExpectedConditions.elementToBeClickable(unemploymentCalculatorsLink)).click();
        return new UnemploymentCalculatorPage(driver);
    }
}
