private WebFormGroup strategy(String id, boolean isNew, boolean other) {

    WebFormGroup fund = fund(id, isNew);

    WebFormGroup strategy = group("INVESTMENT_STRATEGY");

    strategy.getTextFields().add(
            text("INVESTMENT_STRATEGY", other ? "OTHER" : "STANDARD"));

    if (other) {
        strategy.getTextFields().add(
                text("OTHER_STRATEGY_NAME", "Custom strategy"));
    }

    fund.getGroups().add(strategy);

    return fund;
}
