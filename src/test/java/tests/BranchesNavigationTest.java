package tests;

import org.junit.jupiter.api.*;
import pageObjects.BtlBasePage;
import pageObjects.BranchPage;

public class BranchesNavigationTest extends BaseTest {

    @Test
    @DisplayName("ניווט לדף סניפים וערוצי שירות")
    void navigateToBranchesPage() {

        BtlBasePage basePage = new BtlBasePage(driver);
        BranchPage branchPage = basePage.openBranchesPage();

        Assertions.assertTrue(
                driver.getTitle().contains("סניפים"),
                "דף סניפים וערוצי שירות לא נטען"
        );
    }
}
