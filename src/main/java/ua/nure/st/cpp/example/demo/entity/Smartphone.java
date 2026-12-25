package ua.nure.st.cpp.example.demo.entity;

public abstract class Smartphone extends MobilePhone {
    private String os;
    private int ramGb;
    private int storageGb;

    public Smartphone() {
    }

    public Smartphone(long id, Brand brand, String model, double price, int releaseYear,
                      String os, int ramGb, int storageGb) {
        super(id, brand, model, price, releaseYear);
        this.os = os;
        this.ramGb = ramGb;
        this.storageGb = storageGb;
    }

    public String getOs() { return os; }
    public void setOs(String os) { this.os = os; }

    public int getRamGb() { return ramGb; }
    public void setRamGb(int ramGb) { this.ramGb = ramGb; }

    public int getStorageGb() { return storageGb; }
    public void setStorageGb(int storageGb) { this.storageGb = storageGb; }
}