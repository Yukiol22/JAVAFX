package Task_7_3.controller;

import Task_7_3.dao.CurrencyDao;
import Task_7_3.entity.Currency;
import Task_7_3.model.CurrencyList;

import java.util.*;

public class CurrencyController {
    private CurrencyList currencyList = new CurrencyList();
    private CurrencyDao dao = new CurrencyDao();

    public List<Currency> getCurrencies() {
        try {
            return dao.getAllCurrency();
        } catch (Exception e) {
            return new ArrayList<>();
        }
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
        try {
            double fromRate = dao.getRate(from.getAbbreviation());
            double toRate = dao.getRate(to.getAbbreviation());
            double result = amount / fromRate * toRate;
            return "" + Math.round(result * 100) / 100.0;
        } catch (Exception e) {
            return "Database not available";
        }
    }
}
