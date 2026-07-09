package com.cts.dao;

import com.cts.db.DbConnector;
import com.cts.models.AgentModel;
import com.cts.models.UserDetailsModel;
import java.sql.*;
import java.util.ArrayList;


public class AgentDao {
    ArrayList<AgentModel> am_list = new ArrayList<>();
    public ArrayList<AgentModel> getAgents(int c_id){
        Connection con = new DbConnector().getConnector();
        try(Statement st = con.createStatement()){
            ResultSet rs = st.executeQuery("SELECT * FROM agent where cid ="+c_id);
            while(rs.next()){
                AgentModel am = new AgentModel();
                am.setAgnt_id(rs.getInt("agnt_id"));
                am.setAgnt_id(rs.getInt("uid"));
                am.setC_id(rs.getInt(rs.getInt("cid")));
                am_list.add(am);
            }
            st.close();
            con.close();
            return am_list;
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return  null;
    }
    public ArrayList<AgentModel> getAgents(){
        Connection con = new DbConnector().getConnector();
        try(Statement st = con.createStatement()){
            ResultSet rs = st.executeQuery("SELECT * FROM agents LEFT JOIN users USING(uid)");
            while(rs.next()){
                AgentModel am = new AgentModel();
                am.setAgnt_id(rs.getInt("agnt_id"));
                am.setAgnt_id(rs.getInt("uid"));
                am.setC_id(rs.getInt(rs.getInt("cid")));
                am_list.add(am);
            }
            
            st.close();
            con.close();
            return am_list;
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return  null;
    }
    public ArrayList<UserDetailsModel> getAgentsWithoutCompany(){
        ArrayList<UserDetailsModel> udm_l = new ArrayList<>();
        Connection con = new DbConnector().getConnector();
        try(Statement st = con.createStatement()){
            ResultSet rs = st.executeQuery("SELECT * FROM users u LEFT JOIN agents a ON u.uid = a.uid WHERE u.role = 'AGENT' AND a.uid IS NULL AND u.status = 'ACTIVE'");
            while(rs.next()){
                UserDetailsModel am = new UserDetailsModel();
                am.setUid(rs.getInt("uid"));
                am.setEmail(rs.getString("email"));
                am.setUsername(rs.getString("name"));
                udm_l.add(am);
            }
            
            st.close();
            con.close();
            return udm_l;
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return  null;
    }
    public boolean setAgent(AgentModel am){
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst = con.prepareStatement("insert into agents(uid,cid) values(?,?)")){
            pst.setInt(1,am.getUid());
            pst.setInt(2, am.getC_id());
            int x = pst.executeUpdate();
            if(x > 0){
                return true;
            }

        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return false;
    }
}
