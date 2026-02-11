package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BreadcrumbsComponent extends BasePage {

    public BreadcrumbsComponent(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//nav[@aria-label='מיקום באתר']//ol[contains(@class,'breadcrumbs')]")
    private WebElement breadcrumbs;

    public boolean breadcrumbContains(String expectedText) {
        String breadcrumbText =
                wait.until(ExpectedConditions.visibilityOf(breadcrumbs)).getText();
        return breadcrumbText.contains(expectedText);
    }
}
