package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObjects.BtlBasePage;
import pageObjects.BranchPage;

public class BranchDetailsTest extends BaseTest {

    @Test
    @DisplayName("בדיקת הצגת פרטי סניף")
    void verifyBranchDetailsDisplayed() {

        BtlBasePage basePage = new BtlBasePage(driver);
        BranchPage branchPage = basePage.openBranchesPage();


        branchPage.openFirstBranch();


        Assertions.assertTrue(
                branchPage.areAllBranchDetailsDisplayed(),
                "אחד מפרטי הסניף (כתובת / קבלת קהל / מענה טלפוני) אינו מוצג"
        );
    }
}
