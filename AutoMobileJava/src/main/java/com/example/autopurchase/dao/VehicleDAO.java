package com.example.autopurchase.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.autopurchase.db.DBUtil;
import com.example.autopurchase.model.Vehicle;

public class VehicleDAO {

    // -----------------------------------------
    // 1. ADD NEW VEHICLE (Dealer adds a vehicle)
    // -----------------------------------------
    public static boolean addVehicle(String type, String brand, String model, int price, int quantity) {
        String sql = "INSERT INTO vehicles(type, brand, model, price, quantity) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, type);
            ps.setString(2, brand);
            ps.setString(3, model);
            ps.setInt(4, price);
            ps.setInt(5, quantity);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // -----------------------------------------
    // 2. GET ALL VEHICLES (Customer list)
    // -----------------------------------------
    public static List<Vehicle> getAll() {
        List<Vehicle> list = new ArrayList<>();

        String sql = "SELECT * FROM vehicles";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Vehicle(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("price"),
                        rs.getInt("quantity")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // -----------------------------------------
    // 3. REDUCE VEHICLE QUANTITY AFTER PURCHASE
    // -----------------------------------------
    public static boolean reduceQuantity(int id) {
        String sql = "UPDATE vehicles SET quantity = quantity - 1 WHERE id = ? AND quantity > 0";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // -----------------------------------------
    // 4. DELETE VEHICLE (Optional)
    // -----------------------------------------
    public static boolean deleteVehicle(int id) {
        String sql = "DELETE FROM vehicles WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // -----------------------------------------
    // 5. UPDATE VEHICLE QUANTITY (Optional)
    // -----------------------------------------
    public static boolean updateQuantity(int id, int quantity) {
        String sql = "UPDATE vehicles SET quantity = ? WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
