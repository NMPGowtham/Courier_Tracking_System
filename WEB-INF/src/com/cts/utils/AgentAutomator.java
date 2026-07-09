package com.cts.utils;

import com.cts.db.DbConnector;
import java.sql.*;
import java.util.ArrayList;

public class AgentAutomator {
    private final String query = "UPDATE shipments" +
                "SET agnt_id = (SELECT agnt_id FROM agents LEFT JOIN shipments USING(agnt_id) GROUP BY agnt_id ORDER BY count(sid) ASC LIMIT 1)," + 
                "agnt_c_id = (SELECT cid FROM agents LEFT JOIN shipments USING(agnt_id) GROUP BY agnt_id ORDER BY count(sid) ASC LIMIT 1)," + 
                "s_status = \"AGENT ASSIGNED\"," +
                "s_place = \"PROCESSING\" " +
                "WHERE created_at <= (SELECT MIN(created_at) FROM shipments WHERE agnt_id IS NULL ORDER BY created_at LIMIT 1)";
    private final String null_sids_queries = "SELECT sid" +
                "    FROM shipments" +
                "    WHERE agnt_id IS NULL" +
                "    ORDER BY created_at ASC";
    private ArrayList<Integer> getNullShipments(){
        ArrayList<Integer> sid_list = new ArrayList<>();
        
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst = con.prepareStatement(this.null_sids_queries)){
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                sid_list.add(rs.getInt("sid"));
            }
            pst.close();
            con.close();
            return sid_list;
            
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return null;
    }
    public boolean assign(){
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst = con.prepareStatement(this.query)){
            int x = pst.executeUpdate();
            ArrayList<Integer> ns = getNullShipments();
            pst.close();
            con.close();
            if(x > 0 ) return true;
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return false;
    }
}
