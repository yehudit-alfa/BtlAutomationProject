package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BtlBasePage extends BasePage {

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }



    @FindBy(id = "TopQuestions")
    private WebElement searchInput;


    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    private WebElement searchIcon;

    public void search(String text) {

        closeFloatingElementsIfExist();

        wait.until(ExpectedConditions.visibilityOf(searchInput));
        searchInput.clear();
        searchInput.sendKeys(text);

        wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
        searchIcon.click();
    }



    private WebElement getMenuByText(String text) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[normalize-space()='" + text + "']")
                )
        );
    }

    public void clickMenuByEnum(MenuEnum menuEnum) {
        getMenuByText(menuEnum.getLabel()).click();
    }

    public void clickSubMenu(String subMenuText) {
        WebElement subMenu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[normalize-space()='" + subMenuText + "']")
                )
        );
        subMenu.click();
    }


    @FindBy(id = "ctl00_Topmneu_BranchesHyperLink")
    private WebElement branchesButton;

    public BranchPage openBranchesPage() {
        wait.until(ExpectedConditions.elementToBeClickable(branchesButton)).click();
        return new BranchPage(driver);
    }
}
