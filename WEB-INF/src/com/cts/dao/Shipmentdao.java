package com.cts.dao;

import com.cts.db.DbConnector;
import com.cts.models.NotificationModel;
import com.cts.models.ShipmentHistoryModel;
import com.cts.models.ShipmentModel;
import java.sql.*;
import java.util.ArrayList;

public class Shipmentdao {
    NotificationModel nm = null;
    NotificationDao ndao = new NotificationDao();
    public boolean createShipment(int uid,ShipmentModel shipment){
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst = con.prepareStatement("insert into shipments(from_address_id,to_address,pkg_typ,delivery_typ,uid,created_at)"+
                                                        " values(?,?,?,?,?,CURRENT_TIMESTAMP);")){
            pst.setInt(1,shipment.getFrom_address());
            pst.setString(2, shipment.getTo_address());
            pst.setString(3, shipment.getPkg_typ());
            pst.setString(4,shipment.getDelivery_typ());
            pst.setInt(5, uid);
            nm = new NotificationModel();
            nm.setN_title("Shipment Successfully created");
            nm.setN_desc("Please be patient for further notice.");
            nm.setN_type("PROCESSING");
            nm.setUid(uid);
            ndao.createNotification(nm);
            int x = pst.executeUpdate();
            if(x > 0){
                return true;
            }
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return false;
    }

    public ArrayList<ShipmentModel> getShipments(int uid){
        ArrayList<ShipmentModel> s_list = new ArrayList<>();
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst = con.prepareStatement("select * from shipments where uid = ?")){
            pst.setInt(1, uid);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
            ShipmentModel sm = new ShipmentModel();
            sm.setFrom_address(rs.getInt("from_address_id"));
            sm.setTo_address(rs.getString("to_address"));
            sm.setPkg_typ(rs.getString("pkg-typ"));
            sm.setDelivery_typ(rs.getString("delivery_typ"));
            sm.setS_place(rs.getString("s_place"));
            sm.setS_status(rs.getString("s_status"));
            s_list.add(sm);
            }
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return s_list;
    }

    public ArrayList<ShipmentHistoryModel> getShipmentsHistory(int uid){
        ArrayList<ShipmentHistoryModel> s_list = new ArrayList<>();
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst = con.prepareStatement("select * from shipment_history where agent_id = ?")){
            pst.setInt(1, uid);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
            ShipmentHistoryModel sm = new ShipmentHistoryModel();
            sm.setAgent_id(rs.getInt("agent_id"));
            sm.setLocation(rs.getString("location"));
            sm.setShid(rs.getInt("shid"));
            sm.setSid(rs.getInt("sid"));
            sm.setUpdated_at(rs.getDate("updated_at"));
            s_list.add(sm);
            }
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return s_list;
    }

    public ArrayList<ShipmentModel> getShipmentsbyID(int sid){
        ArrayList<ShipmentModel> s_list = new ArrayList<>();
        Connection con = new DbConnector().getConnector();
        String query = "SELECT" +
                        "    s.*, " +
                        "    us.address as user_address, " +
                        "    sh.shid, " +
                        "    sh.location," +
                        "    sh.status as updated_status, " +
                        "    sh.updated_at " +
                        "FROM shipments s " +
                        "LEFT JOIN shipment_history sh " +
                        "    ON s.sid = sh.sid " +
                        "LEFT JOIN user_stored_address us " +
                        "    ON s.from_address_id = us.aid " +
                        "WHERE s.sid = ? " +
                        "ORDER BY sh.updated_at";
        try(PreparedStatement pst = con.prepareStatement(query)){
            pst.setInt(1, sid);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
            ShipmentModel sm = new ShipmentModel();
            sm.setUid(rs.getInt("uid"));
            sm.setFrom_address(rs.getInt("from_address_id"));
            sm.setTo_address(rs.getString("to_address"));
            sm.setPkg_typ(rs.getString("pkg_typ"));
            sm.setDelivery_typ(rs.getString("delivery_typ"));
            sm.setS_place(rs.getString("s_place"));
            sm.setS_status(rs.getString("s_status"));
            sm.setAgnt_id(rs.getInt("agnt_id"));
            sm.setAgnt_c_id(rs.getInt("agnt_c_id"));
            sm.setCreated_at(rs.getDate("created_at"));
            sm.setUpdated_at(rs.getDate("updated_at"));
            sm.setU_address(rs.getString("user_address"));
            s_list.add(sm);
            }
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return s_list;
    }
}
