package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InsurancePremiumPage extends BasePage {

    public InsurancePremiumPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(id = "lbl_title")
    private WebElement pageTitle;


    public boolean isPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle))
                .getText()
                .contains("דמי ביטוח");
    }


    public InsuranceNotWorkingCalculatorPage openCalculator() {

        // סוגר חלונות צפים שחוסמים קליקים
        closeFloatingElementsIfExist();

        WebElement calculatorLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[.//strong[contains(normalize-space(.),'מחשבון')]]")
                )
        );

        scrollToElement(calculatorLink);
        closeFloatingElementsIfExist();
        calculatorLink.click();

        return new InsuranceNotWorkingCalculatorPage(driver);
    }

}
