package ua.nure.st.cpp.example.demo.entity;

public abstract class MobilePhone {
    private long id;
    private Brand brand;
    private String model;
    private double price;
    private int releaseYear;

    public MobilePhone() {
    }

    public MobilePhone(long id, Brand brand, String model, double price, int releaseYear) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.releaseYear = releaseYear;
    }

    public abstract String getPhoneTypeName();

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Brand getBrand() { return brand; }
    public void setBrand(Brand brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
}