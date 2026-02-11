package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pageObjects.BreadcrumbsComponent;
import pageObjects.BtlBasePage;
import pageObjects.MenuEnum;

public class NavigationBreadcrumbTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "אבטלה",
            "ניידות",
            "מזונות",
            "מענק לימודים",
            "סיעוד"
    })
    void breadcrumbTest(String subMenu) {

        BtlBasePage basePage = new BtlBasePage(driver);


        basePage.clickMenuByEnum(MenuEnum.ALLOWANCES_BENEFITS);
        basePage.clickSubMenu(subMenu);

        BreadcrumbsComponent breadcrumbs =
                new BreadcrumbsComponent(driver);

        Assertions.assertTrue(
                breadcrumbs.breadcrumbContains(subMenu),
                "Breadcrumb אינו תואם לדף שנבחר"
        );
    }
}
