package Task_7_4.model;

import Task_7_4.entity.Currency;

import java.util.ArrayList;

public class CurrencyList {
    private ArrayList<Currency> currencies = new ArrayList<>();

    public void addCurrency(Currency currency) {
        currencies.add(currency);
    }

    public ArrayList<Currency> getCurrencies() {
        return currencies;
    }
}