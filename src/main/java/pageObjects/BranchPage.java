package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BranchPage extends BasePage {

    public BranchPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "(//a[contains(@class,'SnifName')])[1]")
    private WebElement firstBranchLink;


    @FindBy(xpath = "//*[contains(text(),'כתובת')]")
    private WebElement addressLabel;

    @FindBy(xpath = "//*[contains(text(),'קבלת קהל')]")
    private WebElement receptionLabel;

    @FindBy(xpath = "//*[contains(text(),'מענה טלפוני')]")
    private WebElement phoneLabel;


    public void openFirstBranch() {
        wait.until(ExpectedConditions.visibilityOf(firstBranchLink));
        scrollToElement(firstBranchLink);

        new Actions(driver)
                .moveToElement(firstBranchLink)
                .click()
                .perform();
    }


    public boolean areAllBranchDetailsDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(addressLabel));
        wait.until(ExpectedConditions.visibilityOf(receptionLabel));
        wait.until(ExpectedConditions.visibilityOf(phoneLabel));

        return addressLabel.isDisplayed()
                && receptionLabel.isDisplayed()
                && phoneLabel.isDisplayed();
    }
}
