package com.cts.models;

import java.util.Date;

public class ReportModel {
    private int sid;
    private int uid;
    private String username;
    private String phone;
    private String from_address;
    private String to_address;
    private String pkgType;
    private String delivery_typ;
    private String s_status;
    private String s_place;
    private String agnt_name;
    private String agnt_contact;
    private String agnt_company_name;
    private Date timestamps;

    public String getAgnt_company_name() {
        return this.agnt_company_name;
    }

    public String getAgnt_contact() {
        return this.agnt_contact;
    }

    public String getAgnt_name() {
        return this.agnt_name;
    }

    public String getDelivery_typ() {
        return this.delivery_typ;
    }

    public String getFrom_address() {
        return this.from_address;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPkgType() {
        return this.pkgType;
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

    public Date getTimestamps() {
        return this.timestamps;
    }

    public String getTo_address() {
        return this.to_address;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUsername() {
        return this.username;
    }

    
    public void setAgnt_company_name(String agnt_company_name) {
        this.agnt_company_name = agnt_company_name;
    }

    public void setAgnt_contact(String agnt_contact) {
        this.agnt_contact = agnt_contact;
    }

    public void setAgnt_name(String agnt_name) {
        this.agnt_name = agnt_name;
    }

    public void setDelivery_typ(String delivery_typ) {
        this.delivery_typ = delivery_typ;
    }

    public void setFrom_address(String from_address) {
        this.from_address = from_address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPkgType(String pkgType) {
        this.pkgType = pkgType;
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

    public void setTimestamps(Date timestamps) {
        this.timestamps = timestamps;
    }

    public void setTo_address(String to_address) {
        this.to_address = to_address;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
