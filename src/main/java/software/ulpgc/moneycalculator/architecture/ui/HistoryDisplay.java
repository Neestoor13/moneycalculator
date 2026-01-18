package software.ulpgc.moneycalculator.architecture.ui;

import software.ulpgc.moneycalculator.architecture.model.Money;

public interface HistoryDisplay {
    void add(Money input, Money output);
}
