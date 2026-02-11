package tests;

import org.junit.jupiter.api.*;
import pageObjects.*;

public class UnemploymentCalculationTest extends BaseTest {

    @Test
    @DisplayName("חישוב דמי אבטלה – בדיקת הופעת תוצאות")
    void calculateUnemploymentBenefits() {

        BtlBasePage basePage = new BtlBasePage(driver);

        basePage.clickMenuByEnum(MenuEnum.ALLOWANCES_BENEFITS);
        basePage.clickSubMenu("אבטלה");

        UnemploymentEntryPage entryPage =
                new UnemploymentEntryPage(driver);

        UnemploymentCalculatorPage calculator =
                entryPage.openUnemploymentCalculators();

        calculator.openCalculator();
        calculator.fillStepOne();
        calculator.fillSalariesAndContinue();

        UnemploymentResultPage resultPage =
                new UnemploymentResultPage(driver);

        Assertions.assertTrue(
                resultPage.areResultsDisplayed(),
                "תוצאות חישוב דמי אבטלה לא מוצגות"
        );
    }
}
