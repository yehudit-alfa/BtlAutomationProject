package pageObjects;

public enum MenuEnum {

    RIGHTS_FULFILLMENT("מיצוי זכויות"),
    ALLOWANCES_BENEFITS("קצבאות והטבות"),
    INSURANCE_PREMIUMS("דמי ביטוח"),
    CONTACT_US("יצירת קשר");

    private final String label;

    MenuEnum(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
