package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObjects.BtlBasePage;

public class SearchTest extends BaseTest {

    @Test
    @DisplayName("בדיקת חיפוש – חישוב סכום דמי לידה ליום")
    void searchMaternityCalculation() {

        BtlBasePage basePage = new BtlBasePage(driver);
        basePage.search("חישוב סכום דמי לידה ליום");

        Assertions.assertTrue(
                driver.getPageSource().contains("חישוב סכום דמי לידה ליום"),
                "דף חישוב סכום דמי לידה ליום לא נטען"
        );
    }
}
