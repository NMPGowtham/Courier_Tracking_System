package com.cts.dao;

import com.cts.db.DbConnector;
import com.cts.models.AgentCompanyModel;
import java.sql.*;
import java.util.ArrayList;

public class AgentCompanyDao {
    public ArrayList<AgentCompanyModel> getCompanies(){
        ArrayList<AgentCompanyModel> ac = new ArrayList<>();
        Connection con = new DbConnector().getConnector();
        try(Statement st = con.createStatement()){
            ResultSet rs = st.executeQuery("SELECT * FROM agent_companies");
            while(rs.next()){
                AgentCompanyModel acm = new AgentCompanyModel();
                acm.setC_id(rs.getInt("cid"));
                acm.setC_name(rs.getString("c_name"));
                ac.add(acm);
            }
            st.close();
            con.close();
            return ac;
        }catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return null;
    }
    public boolean setAgentCompany(AgentCompanyModel acm){
        Connection con = new DbConnector().getConnector();
        try(PreparedStatement pst= con.prepareStatement("insert into agent_companies(c_name) values(?)")){
            // pst.setInt(1, acm.getC_id());
            pst.setString(1, acm.getC_name());
            int success = pst.executeUpdate();
            pst.close();
            con.close();
            if(success > 0){
                return true;
            }
        } catch(SQLException e){
            e.printStackTrace(System.err);
        }
        return false;
    }
}
