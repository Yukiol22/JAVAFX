package Task_7_4.controller;

import Task_7_4.dao.CurrencyDao;
import Task_7_4.entity.Currency;
import Task_7_4.entity.Transaction;
import Task_7_4.dao.TransactionDao;
import java.util.ArrayList;
import java.util.List;

public class CurrencyController {
    private CurrencyDao dao = new CurrencyDao();
    private TransactionDao transactionDao = new TransactionDao();

    public CurrencyController() {
        try {
            if (dao.getAllCurrency().isEmpty()) {
                dao.persist(new Currency("EUR", "Euro", 1.0));
                dao.persist(new Currency("USD", "US Dollar", 1.10));
                dao.persist(new Currency("GBP", "British Pound", 0.84));
                dao.persist(new Currency("JPY", "Japanese Yen", 174.0));
                dao.persist(new Currency("SEK", "Swedish Krona", 11.21));
                dao.persist(new Currency("VND", "Vietnamese Dong", 28279.0));
                dao.persist(new Currency("NOK", "Norwegian Krone", 10.64));
                dao.persist(new Currency("CHF", "Swiss Franc", 0.92));
                dao.persist(new Currency("CAD", "Canadian Dollar", 1.54));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        }

        public List<Currency> getCurrencies () {
            try {
                return dao.getAllCurrency();
            } catch (Exception e) {
                return new ArrayList<>();
            }
        }

        public String convert (String amountText, Currency from, Currency to){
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
                transactionDao.persist(new Transaction(amount, from, to));   // ← add
                return "" + Math.round(result * 100) / 100.0;
            } catch (Exception e) {
                return "Database not available";
            }
        }
}

