package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class InsuranceCalculationResultPage extends BasePage {

    public InsuranceCalculationResultPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(css = "div.ResultText")
    private WebElement resultContainer;


    @FindBy(css = "ul.CalcResult li")
    private List<WebElement> resultRows;

    public boolean areResultsDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(resultContainer));
        scrollToElement(resultContainer);
        return resultContainer.isDisplayed();
    }

    public int getNationalInsuranceAmount() {
        return getAmountByText("דמי ביטוח לאומי");
    }

    public int getHealthInsuranceAmount() {
        return getAmountByText("דמי ביטוח בריאות");
    }

    public int getTotalInsuranceAmount() {
        return getAmountByText("סך הכל");
    }

    private int getAmountByText(String keyword) {
        for (WebElement row : resultRows) {
            if (row.getText().contains(keyword)) {
                String number =
                        row.findElement(org.openqa.selenium.By.tagName("strong"))
                                .getText()
                                .replaceAll("[^0-9]", "");
                return Integer.parseInt(number);
            }
        }
        throw new RuntimeException("לא נמצא סכום עבור: " + keyword);
    }
}
