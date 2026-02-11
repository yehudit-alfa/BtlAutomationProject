package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class UnemploymentCalculatorPage extends BasePage {

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'חישוב דמי אבטלה')]")
    private WebElement unemploymentCalculatorLink;

    @FindBy(name = "ctl00$ctl43$g_2ccdbe03_122a_4c30_928f_60300c0df306$ctl00$AvtalaWizard$DynDatePicker_PiturimDate$Date")
    private WebElement endWorkDateInput;

    @FindBy(xpath = "//label[contains(text(),'28')]/preceding-sibling::input")
    private WebElement ageAbove28Option;

    @FindBy(xpath = "//input[@value='המשך']")
    private WebElement continueButton;

    @FindBy(xpath = "//h2[contains(text(),'שלב 2')]")
    private WebElement stepTwoTitle;

    @FindBy(css = "input.txtbox_sallary")
    private List<WebElement> salaryInputs;

    public void openCalculator() {
        closeFloatingElementsIfExist();
        wait.until(ExpectedConditions.elementToBeClickable(unemploymentCalculatorLink)).click();
    }

    public void fillStepOne() {
        wait.until(ExpectedConditions.visibilityOf(endWorkDateInput))
                .sendKeys(getYesterday());

        ageAbove28Option.click();

        scrollToElement(continueButton);
        closeFloatingElementsIfExist();
        continueButton.click();
    }

    public boolean isStepTwoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(stepTwoTitle)).isDisplayed();
    }

    public void fillSalariesAndContinue() {
        wait.until(ExpectedConditions.visibilityOfAllElements(salaryInputs));
        for (WebElement input : salaryInputs) {
            input.clear();
            input.sendKeys("1000");
        }

        scrollToElement(continueButton);
        closeFloatingElementsIfExist();
        continueButton.click();
    }

    private String getYesterday() {
        return LocalDate.now().minusDays(1)
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
