package com.sibsutis.devices;

 public class Phone extends Device{

    private int id;
    private int price;
    private  String ip;

    public Phone(int id, int price){
        super(id, price, "");
    }

    public Phone(int id, int price, String ip){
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
        return "Phone";
    }

    public boolean  equals(Phone instance) {
        if (this.getId() != instance.getId() &&
        !this.getIp().equals(instance.getIp()) &&
        this.getPrice() != instance.getPrice())
        {
            return  false;
        }
    }

    public int hashcode() {
        return this.getId()+this.getIp().hashCode()*31+this.getPrice();
    }
 }