package com.cts.models;

import java.util.Date;

public class ShipmentHistoryModel {
    private int shid;
    private int sid;
    private String location;
    private String status;
    private int agent_id;
    private Date updated_at;

    public int getAgent_id() {
        return agent_id;
    }

    public String getLocation() {
        return location;
    }

    public int getShid() {
        return shid;
    }

    public int getSid() {
        return sid;
    }

    public String getStatus() {
        return status;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setAgent_id(int agent_id) {
        this.agent_id = agent_id;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setShid(int shid) {
        this.shid = shid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }
    
}
