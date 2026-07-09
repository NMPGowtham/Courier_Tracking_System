package com.cts.models;

public class AgentModel {
    private int agnt_id;
    private int uid;
    private int c_id;

    public void setAgnt_id(int agnt_id) {
        this.agnt_id = agnt_id;
    }

    public void setC_id(int c_id) {
        this.c_id = c_id;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public int getAgnt_id() {
        return this.agnt_id;
    }

    public int getC_id() {
        return this.c_id;
    }

    public int getUid() {
        return this.uid;
    }
    
}
