package com.pluralsight;

public class CellPhone {
    private int serialNumber;
    private String model;
    private String carrier;
    private String phoneNumber;
    private String owner;

    public CellPhone() {
        serialNumber = 0;
        model = "";
        carrier = "";
        phoneNumber = "";
        owner = "";
    }

    public CellPhone(String phoneNumber, String owner, String carrier, int serialNumber, String model) {
        this.phoneNumber = phoneNumber;
        this.owner = owner;
        this.carrier = carrier;
        this.serialNumber = serialNumber;
        this.model = model;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void dial(String number) {
        System.out.println("\n" + owner + "'s phone is calling " + number);
    }
    //dial_CellPhone
    //return owners number
    public void dial(CellPhone phone){
        System.out.println(owner+"'s phone is calling: "+ phone.getPhoneNumber());
    }


}