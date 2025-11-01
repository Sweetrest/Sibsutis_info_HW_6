package com.sibsutis.devices;

 public class PC extends Device{

    private int id;
    private int price;
    private  String ip;

    public PC(int id, int price){
        super(id, price, "");
    }

    public PC(int id, int price, String ip){
        super(id, price, ip);
    }

    @Override public int getId() {
        return id;
    }

    @Override public String getIp() {
        return ip;
    }

    @Override public int getPrice() {
        return price;
    }

    public String getDeviceType() {
        return "Personal Computer";
    }

    public boolean  equals(PC instance) {
        if (
        this.getId() == instance.getId() &&
        this.getIp().equals(instance.getIp()) &&
        this.getPrice() == instance.getPrice())
        {
            return  true;
        }
        else{
            return false;
        }
    }
 }