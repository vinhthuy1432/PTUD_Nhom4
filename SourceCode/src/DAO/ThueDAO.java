package DAO;

import ConnectDB.Connect; 
import Entity.Thue; 
import java.sql.*; 
import java.util.*;

public class ThueDAO { 
    public List<Thue> getAll() throws SQLException {
        List<Thue> a = new ArrayList<Thue>();
        
        try (Statement s = Connect.getConnection().createStatement();
             ResultSet r = s.executeQuery("SELECT maThue,tenThue,phanTram FROM Thue ORDER BY tenThue")) {
            while (r.next()) 
                a.add(new Thue(r.getString(1), r.getString(2), r.getBigDecimal(3)));
        } 
        
        return a;
    } 

    public Thue timTheoMa(String ma) throws SQLException {
        for (Thue t : getAll()) 
            if (t.getMaThue().equals(ma)) 
                return t;
                
        return null;
    } 

    public boolean them(Thue t) throws SQLException {
        try (PreparedStatement p = Connect.getConnection().prepareStatement("INSERT INTO Thue(maThue,tenThue,phanTram) VALUES(?,?,?)")) {
            p.setString(1, t.getMaThue());
            p.setString(2, t.getTenThue());
            p.setBigDecimal(3, t.getPhanTram());
            
            return p.executeUpdate() == 1;
        }
    } 
}
