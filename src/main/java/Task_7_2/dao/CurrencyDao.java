package Task_7_2.dao;
import Task_7_2.entity.Currency;
import java.sql.*;
import Task_7_2.datasource.MariaDbConnection;
import java.util.*;
public class CurrencyDao {

    public List<Currency> getAllCurrency(){
        Connection conn = MariaDbConnection.getConnection();
        String sql = "Select abbreviation, name, rate from currency.currency";
        List<Currency> currencies = new ArrayList<Currency>();
        try {
            Statement state = conn.createStatement();
            ResultSet rs = state.executeQuery(sql);
            while (rs.next()){
                String abbreviation = rs.getNString(1);
                String name = rs.getNString(2);
                double rate = rs.getDouble(3);
                Currency curr = new Currency(abbreviation,name,rate);
                currencies.add(curr);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return currencies;
    }

    public double getRate(String abbreviation) {
        Connection conn = MariaDbConnection.getConnection();
        if (conn == null) {
            return -1;
        }

        String sql = "SELECT rate FROM CURRENCY.currency WHERE abbreviation = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, abbreviation);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}

