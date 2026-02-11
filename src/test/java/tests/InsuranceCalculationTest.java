package tests;

import org.junit.jupiter.api.*;
import pageObjects.*;

public class InsuranceCalculationTest extends BaseTest {

    @Test
    @DisplayName("חישוב דמי ביטוח לאומי – תלמיד ישיבה")
    void calculateInsuranceForStudent() {

        BtlBasePage basePage = new BtlBasePage(driver);

        basePage.clickMenuByEnum(MenuEnum.INSURANCE_PREMIUMS);
        basePage.clickSubMenu("דמי ביטוח לאומי");

        InsurancePremiumPage premiumPage =
                new InsurancePremiumPage(driver);


        Assertions.assertTrue(
                premiumPage.isPageLoaded(),
                "דף דמי ביטוח לאומי לא נטען"
        );

        InsuranceNotWorkingCalculatorPage calculator =
                premiumPage.openCalculator();

        calculator.fillBirthDateForStudent();
        Assertions.assertTrue(calculator.isStepTwoDisplayed());

        calculator.fillDisabilityStep();
        Assertions.assertTrue(calculator.isFinishStepDisplayed());

        InsuranceCalculationResultPage resultPage =
                new InsuranceCalculationResultPage(driver);

        Assertions.assertTrue(
                resultPage.areResultsDisplayed(),
                "תוצאות החישוב אינן מוצגות"
        );
        Assertions.assertEquals(48, resultPage.getNationalInsuranceAmount());
        Assertions.assertEquals(12300, resultPage.getHealthInsuranceAmount());
        Assertions.assertEquals(171, resultPage.getTotalInsuranceAmount());

    }
}
