package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class InsuranceNotWorkingCalculatorPage extends BasePage {

    public InsuranceNotWorkingCalculatorPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//label[contains(normalize-space(.),'תלמיד ישיבה')]")
    private WebElement yeshivaStudentOption;

    @FindBy(xpath = "//label[contains(text(),'זכר')]")
    private WebElement maleOption;

    @FindBy(name =
            "ctl00$ctl43$g_642b1586_5c41_436a_a04c_e3b5ba94ba69$ctl00$InsuranceNotSachirWizard$DynDatePicker_BirthDate$Date")
    private WebElement birthDateInput;

    @FindBy(xpath = "//input[@value='המשך']")
    private WebElement continueButton;

    @FindBy(xpath = "//label[normalize-space()='לא']")
    private WebElement disabilityNoOption;

    @FindBy(xpath = "//*[contains(text(),'צעד שני')]")
    private WebElement stepTwoTitle;

    @FindBy(xpath = "//*[contains(text(),'סיום')]")
    private WebElement finishTitle;


    public void fillBirthDateForStudent() {

        closeFloatingElementsIfExist();

        wait.until(ExpectedConditions.visibilityOf(yeshivaStudentOption));
        scrollToElement(yeshivaStudentOption);
        yeshivaStudentOption.click();

        wait.until(ExpectedConditions.visibilityOf(maleOption));
        scrollToElement(maleOption);
        maleOption.click();

        wait.until(ExpectedConditions.visibilityOf(birthDateInput));
        birthDateInput.clear();
        birthDateInput.sendKeys(generateBirthDate());

        closeFloatingElementsIfExist();
        continueButton.click();
    }

    public boolean isStepTwoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(stepTwoTitle)).isDisplayed();
    }

    public void fillDisabilityStep() {

        closeFloatingElementsIfExist();

        wait.until(ExpectedConditions.visibilityOf(disabilityNoOption));
        scrollToElement(disabilityNoOption);
        disabilityNoOption.click();

        closeFloatingElementsIfExist();
        continueButton.click();
    }

    public boolean isFinishStepDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(finishTitle)).isDisplayed();
    }


    private String generateBirthDate() {
        LocalDate max = LocalDate.now().minusYears(18).minusDays(1);
        LocalDate min = LocalDate.now().minusYears(70);
        long days = max.toEpochDay() - min.toEpochDay();

        return min.plusDays(new Random().nextInt((int) days))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
