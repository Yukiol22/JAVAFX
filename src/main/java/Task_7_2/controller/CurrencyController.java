package Task_7_2.controller;

import Task_7_2.entity.Currency;
import Task_7_2.model.CurrencyList;
import Task_7_2.dao.CurrencyDao;
import java.util.*;

public class CurrencyController {
    private CurrencyList currencyList = new CurrencyList();
    private CurrencyDao dao = new CurrencyDao();

    public List<Currency> getCurrencies() {
        return dao.getAllCurrency();
    }

    public String convert(String amountText, Currency from, Currency to) {
        if (from == null || to == null) {
            return "Choose both currencies";
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText.replace(",", "."));
        } catch (NumberFormatException e) {
            return "Invalid amount";
        }

        double fromRate = dao.getRate(from.getAbbreviation());
        double toRate = dao.getRate(to.getAbbreviation());
        if (fromRate < 0 || toRate < 0) {
            return "Database not available";
        }

        double result = amount / fromRate * toRate;
        return "" + Math.round(result * 100) / 100.0;
    }
}