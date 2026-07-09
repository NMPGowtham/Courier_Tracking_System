package com.cts.dao;

import com.cts.db.DbConnector;
import com.cts.models.NotificationModel;
import java.sql.*;
import java.util.ArrayList;

public class NotificationDao {
    public ArrayList<NotificationModel> getNotifications(int uid){

        ArrayList<NotificationModel> n_list = new ArrayList<>();
        Connection con = new DbConnector().getConnector();
        try{
            try (PreparedStatement pst = con.prepareStatement("select * from notifications where uid = ? or n_type='GLOBAL'")) {
                pst.setInt(1, uid);
                ResultSet rs = pst.executeQuery();
                while(rs.next()){
                    NotificationModel nm = new NotificationModel();
                    nm.setN_id(rs.getInt("n_id"));
                    nm.setN_title(rs.getString("n_title"));
                    nm.setN_desc(rs.getString("n_desc"));
                    nm.setN_type(rs.getString("n_type"));
                    nm.setCreateted_at(rs.getDate("created_at"));
                    n_list.add(nm);
                }
            }
            
            con.close();
            return n_list;
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return null;
    }
    public boolean createNotification(NotificationModel notification){
        Connection con = new DbConnector().getConnector();
        try{
            try (PreparedStatement pst = con.prepareStatement("INSERT INTO notifications" +
                    "(uid, n_type, n_title, n_desc, created_at)" +
                    "VALUES" +
                    "(?,?,?,?,CURRENT_TIMESTAMP)")) {
                
                pst.setInt(1, notification.getUid());
                pst.setString(2, notification.getN_type());
                pst.setString(3, notification.getN_title());
                pst.setString(4, notification.getN_desc());
                int x = pst.executeUpdate();
                if(x > 0){
                    pst.close();
                    con.close();
                    return true;
                }
            }
            con.close();
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return false;
    }
}
