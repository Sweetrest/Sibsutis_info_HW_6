package com.sibsutis.devices;

 public class Device{
    private int id;
    private int price;
    private  String ip;

    public Device(int id, int price, String ip){
        this.id =id;
        this.price=price;
        this.ip=ip;
    }

    public int getId() {
        return id;
    }

    public String getIp() {
        return ip;
    }

    public int getPrice() {
        return price;
    }
 }