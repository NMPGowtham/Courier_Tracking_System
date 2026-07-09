package com.cts.models;

import java.util.Date;


public class NotificationModel {
    int n_id = 0;
    int uid = 0;
    String n_type = "";
    String n_title = "";
    String n_desc = "";
    Date createted_at;

    public NotificationModel(int id, int uid,String type,String title, String desc){
        this.n_id = id;
        this.uid = uid;
        this.n_type = type;
        this.n_title = title;
        this.n_desc = desc;
    }

    public NotificationModel() {
    }

    public String getN_desc() {
        return this.n_desc;
    }

    public int getN_id() {
        return this.n_id;
    }

    public String getN_title() {
        return this.n_title;
    }

    public String getN_type() {
        return this.n_type;
    }

    public int getUid() {
        return this.uid;
    }

    public Date getCreateted_at() {
        return this.createted_at;
    }


    public void setN_desc(String n_desc) {
        this.n_desc = n_desc;
    }

    public void setN_id(int n_id) {
        this.n_id = n_id;
    }

    public void setN_title(String n_title) {
        this.n_title = n_title;
    }

    public void setN_type(String n_type) {
        this.n_type = n_type;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setCreateted_at(Date createted_at) {
        this.createted_at = createted_at;
    }
    
}
