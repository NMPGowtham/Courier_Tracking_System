package com.cts.models;

import java.util.Date;

public class ShipmentModel {
    int sid;
    int uid;
    int from_address;
    String u_address;
    String to_address;
    String pkg_typ;
    String delivery_typ ;
    String s_status ;
    String s_place ;
    int agnt_id ;
    int agnt_c_id;
    Date created_at ;
    Date updated_at;

    public ShipmentModel(int sid, int uid, int from_address, String to_address, String pkg_typ, String delivery_typ, String s_status, String s_place, int agnt_id, int agnt_c_id, Date created_at, Date update_at) {
        this.sid = sid;
        this.uid = uid;
        this.from_address = from_address;
        this.to_address = to_address;
        this.pkg_typ = pkg_typ;
        this.delivery_typ = delivery_typ;
        this.s_status = s_status;
        this.s_place = s_place;
        this.agnt_id = agnt_id;
        this.agnt_c_id = agnt_c_id;
        this.created_at = created_at;
        this.updated_at = update_at;
    }

    public ShipmentModel() {
    }

    public int getAgnt_c_id() {
        return this.agnt_c_id;
    }

    public int getAgnt_id() {
        return this.agnt_id;
    }

    public Date getCreated_at() {
        return this.created_at;
    }

    public String getDelivery_typ() {
        return this.delivery_typ;
    }

    public int getFrom_address() {
        return this.from_address;
    }

    public String getU_address() {
        return this.u_address;
    }
    

    public String getPkg_typ() {
        return this.pkg_typ;
    }

    public String getS_place() {
        return this.s_place;
    }

    public String getS_status() {
        return this.s_status;
    }

    public int getSid() {
        return this.sid;
    }

    public String getTo_address() {
        return this.to_address;
    }

    public int getUid() {
        return this.uid;
    }

    public Date getUpdated_at() {
        return this.updated_at;
    }

    
    public void setAgnt_c_id(int agnt_c_id) {
        this.agnt_c_id = agnt_c_id;
    }

    public void setAgnt_id(int agnt_id) {
        this.agnt_id = agnt_id;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public void setDelivery_typ(String delivery_typ) {
        this.delivery_typ = delivery_typ;
    }

    public void setFrom_address(int from_address) {
        this.from_address = from_address;
    }

    public void setPkg_typ(String pkg_typ) {
        this.pkg_typ = pkg_typ;
    }

    public void setS_place(String s_place) {
        this.s_place = s_place;
    }

    public void setS_status(String s_status) {
        this.s_status = s_status;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setTo_address(String to_address) {
        this.to_address = to_address;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

    public void setU_address(String u_address) {
        this.u_address = u_address;
    }
    
}
