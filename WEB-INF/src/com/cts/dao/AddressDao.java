package com.cts.dao;
import com.cts.db.DbConnector;
import com.cts.models.AddressModel;
import java.sql.*;
import java.util.ArrayList;

public class AddressDao {
    public boolean setAddress(AddressModel adm){
        try {
            DbConnector dbc = new DbConnector();
            Connection con = dbc.getConnector();
            PreparedStatement pst = con.prepareStatement("insert into user_stored_address(uid,address) values(?, ?)");
            pst.setInt(1, adm.getUid());
            pst.setString(2, adm.getAddress());
            pst.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace(System.err);
            return false;
        }
        return true;
    }
    public ArrayList<AddressModel> getAddresseList(int uid){
        ArrayList<AddressModel> AddressList = new ArrayList<>();
        try {
            DbConnector dbc = new DbConnector();
            Connection con = dbc.getConnector();
            PreparedStatement pst = con.prepareStatement("select * from user_stored_address where uid = ? ");
            pst.setInt(1, uid);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                AddressModel address = new AddressModel(rs.getInt("aid") ,uid, rs.getString("address"));
                AddressList.add(address);
            }
        } catch (SQLException e) {
            e.printStackTrace(System.err);
        }
        
        return AddressList;
    }
}
