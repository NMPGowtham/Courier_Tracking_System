package com.cts.dao;
import com.cts.db.DbConnector;
import com.cts.models.UserDetailsModel;
import java.sql.*;
import java.util.ArrayList;

public class UserDao{

    public UserDetailsModel login(UserDetailsModel udm){
        try {
            DbConnector dbc = new DbConnector();
            Connection con = dbc.getConnector();
            PreparedStatement pst = con.prepareStatement("select * from users where email = ? LIMIT 1");
            pst.setString(1, udm.getEmail());
            ResultSet rs = pst.executeQuery();
            if (udm.getPassword().equals( rs.getString("password")) && rs.getString("status").equals("ACTIVE")) {
                while (rs.next()) {
                    udm.setUid((int) rs.getInt("uid"));
                    udm.setEmail(rs.getString("email"));
                    udm.setUsername(rs.getString("name"));
                    udm.setPhone(rs.getString("phone"));
                    udm.setRole(rs.getString("role"));
                }
                return udm;
            }else{
                return null;
            }
            
        } catch (SQLException e) {
            e.printStackTrace(System.err);
        }
        return null;
    }
    public boolean register(UserDetailsModel udm){
        try {
            DbConnector dbc = new DbConnector();
            Connection con = dbc.getConnector();
            
            PreparedStatement pst = con.prepareStatement("insert into users(name, email, password, phone, role, status) values(?,?,?,?,?,?)");
            pst.setString(1, udm.getUsername());
            pst.setString(2, udm.getEmail());
            pst.setString(3, udm.getPassword());
            pst.setString(4, udm.getPhone());
            pst.setString(5, udm.getRole());
            pst.setString(6, "ACTIVE");
            pst.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace(System.err);
            return false;
        }
        return true;
    }
    public ArrayList<UserDetailsModel> getUsers(){
        ArrayList<UserDetailsModel> usrs = new ArrayList<>();
        DbConnector dbc = new DbConnector();
        Connection con = dbc.getConnector();
        try {
            PreparedStatement pst = con.prepareStatement("select * from users");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) { 
                UserDetailsModel usr = new UserDetailsModel();
                usr.setUid(rs.getInt("uid"));
                usr.setEmail(rs.getString("email"));
                usr.setUsername(rs.getString("name"));
                usr.setPhone(rs.getString("phone"));
                usr.setRole(rs.getString("role"));
                usr.setStatus(rs.getString("status"));
                usrs.add(usr);
            }
            return  usrs;
        } catch (SQLException e) {
            e.printStackTrace(System.err);
            return null;
        }
    }
    public UserDetailsModel getUser(int uid){
        DbConnector dbc = new DbConnector();
        Connection con = dbc.getConnector();
        try {
            PreparedStatement pst = con.prepareStatement("select * from users where uid = ? limit 1");
            pst.setInt(1, uid);
            ResultSet rs = pst.executeQuery();
            UserDetailsModel usr = new UserDetailsModel();
            while (rs.next()) { 
                
                usr.setUid(rs.getInt("uid"));
                usr.setEmail(rs.getString("email"));
                usr.setUsername(rs.getString("name"));
                usr.setPhone(rs.getString("phone"));
                usr.setRole(rs.getString("role"));
                usr.setStatus(rs.getString("status"));
            }
            return  usr;
        } catch (SQLException e) {
            e.printStackTrace(System.err);
            return null;
        }
    }
}