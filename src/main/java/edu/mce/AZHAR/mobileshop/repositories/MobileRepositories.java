package edu.mce.AZHAR.mobileshop.repositories;

import edu.mce.AZHAR.mobileshop.interfaces.MobileCRUD;
import edu.mce.AZHAR.mobileshop.models.Mobile;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class MobileRepositories implements MobileCRUD {
    private List<Mobile> mobiles;

    public MobileRepositories(){
        mobiles = new ArrayList<Mobile>();
    }

    @Override
    public int createMobile(Mobile mobile) {
        Connection con= null;
        PreparedStatement ps= null;
        String query= "INSERT INTO MOBILE (brand,model,year_launched,price) VALUES(?,?,?,?)";
        int rowinserted = 0;
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile_db", "root", "cse123");
            ps = con.prepareStatement(query);
            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYear_launched());
            ps.setDouble(4, mobile.getPrice());
            rowinserted = ps.executeUpdate();
            ps.close();
            con.close();
        }catch(SQLException e) {
            System.err.println("ERROR WHILE CRETING A NEW MOBILE:" + e.getMessage());
        }
         return rowinserted;
        }

    @Override
    public List<Mobile> readMobiles() {
        mobiles.clear();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query="SELECT id,brand,model,year_launched,price From mobile";

        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile_db", "root", "cse123");
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) {
                Long id = rs.getLong(1);
                String brand = rs.getString(2);
                String model = rs.getString(3);
                Integer year_launched = rs.getInt(4);
                Double price = rs.getDouble(5);

                mobiles.add(new Mobile(id, brand, model, year_launched, price));
            }
            rs.close();
            ps.close();
            con.close();

        }catch(SQLException e){
            System.err.println("ERROR WHILE READING ALL MOBILE:" + e.getMessage());
        }
        return mobiles;

    }


    @Override
    public int updateMobile(Mobile mobile) {
        Connection con = null;
        PreparedStatement ps = null;
        String query = "UPDATE mobile SET brand=?, model=?, year_launched=?, price=? WHERE id = ?";
        int rowsUpdated = 0;
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mobile_db",
                    "root",
                    "cse123"
            );
            ps = con.prepareStatement(query);
            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYear_launched());
            ps.setDouble(4, mobile.getPrice());
            ps.setLong(5, mobile.getId());
            rowsUpdated = ps.executeUpdate();
            ps.close();
            con.close();
        } catch (SQLException e) {
            System.err.println("Error while updating Mobile: " + e.getMessage());
        }
        return rowsUpdated;
    }


    @Override
    public int deleteMobile(Long id) {
        Connection con = null;
        PreparedStatement ps = null;
        String query = "DELETE FROM mobile WHERE id = ? ";
        int rowsDeleted = 0;
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mobile_db",
                    "root", "cse123"
            );
            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rowsDeleted = ps.executeUpdate();
            ps.close();
            con.close();
        } catch (SQLException e) {
            System.err.println("Error While deleting Mobile: " + e.getMessage());
        }
        return rowsDeleted;

    }

    @Override
    public Mobile readMobile(Long id) {
        return null;
    }

}






