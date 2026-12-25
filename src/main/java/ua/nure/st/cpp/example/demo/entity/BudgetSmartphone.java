package ua.nure.st.cpp.example.demo.entity;
// Budget smartphone category
public class BudgetSmartphone extends Smartphone {
    private int cameraMp;
    private boolean has5G;
    // Empty default constructor
    public BudgetSmartphone() {
    }
    // Full constructor: passes common fields to the parent class Smartphone and sets the camera and 5G capability
    public BudgetSmartphone(long id, Brand brand, String model, double price, int releaseYear,
                            String os, int ramGb, int storageGb, int cameraMp, boolean has5G) {
        super(id, brand, model, price, releaseYear, os, ramGb, storageGb);
        this.cameraMp = cameraMp;
        this.has5G = has5G;
    }
    // Returns the name of the phone type, for reference against the `phone_types` directory in the database
    @Override
    public String getPhoneTypeName() {
        return "BudgetSmartphone";
    }

    public int getCameraMp() { return cameraMp; }
    public void setCameraMp(int cameraMp) { this.cameraMp = cameraMp; }

    public boolean isHas5G() { return has5G; }
    public void setHas5G(boolean has5G) { this.has5G = has5G; }
    // Generates a string containing all of a smartphone's specifications, suitable for convenient output to the console
    @Override
    public String toString() {
        return "BudgetSmartphone{id=" + getId() + ", brand=" + getBrand() + ", model='" + getModel() +
                "', price=" + getPrice() + ", year=" + getReleaseYear() +
                ", os='" + getOs() + "', ram=" + getRamGb() + "GB, storage=" + getStorageGb() +
                "GB, camera=" + cameraMp + "MP, 5G=" + has5G + "}";
    }
}