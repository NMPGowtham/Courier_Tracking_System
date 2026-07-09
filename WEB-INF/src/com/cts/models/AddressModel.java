package com.cts.models;

public class AddressModel {
    int aid;
    int uid;
    String address;

    public AddressModel(int aid,int uid, String address) {
        this.uid = uid;
        this.aid = aid;
        this.address = address;
    }

    public AddressModel(int uid, String address) {
        this.uid = uid;
        this.address = address;
    }

    public AddressModel() {
    }

    public String getAddress() {
        return this.address;
    }

    public int getUid() {
        return this.uid;
    }

    public int getAid() {
        return this.aid;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

}
