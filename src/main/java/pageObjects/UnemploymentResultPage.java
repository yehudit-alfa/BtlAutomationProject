package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UnemploymentResultPage extends BasePage {

    public UnemploymentResultPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//label[contains(text(),'שכר יומי ממוצע לצורך חישוב דמי אבטלה')]/following-sibling::span")
    private WebElement averageDailyWage;

    @FindBy(xpath = "//label[contains(text(),'דמי אבטלה ליום')]/following-sibling::span")
    private WebElement dailyUnemploymentFee;

    @FindBy(xpath = "//label[contains(text(),'דמי אבטלה לחודש')]/following-sibling::span")
    private WebElement monthlyUnemploymentFee;

    public boolean areResultsDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(averageDailyWage));
        wait.until(ExpectedConditions.visibilityOf(dailyUnemploymentFee));
        wait.until(ExpectedConditions.visibilityOf(monthlyUnemploymentFee));
        return true;
    }
}
