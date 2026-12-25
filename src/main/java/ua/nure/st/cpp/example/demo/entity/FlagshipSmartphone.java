package ua.nure.st.cpp.example.demo.entity;
// Flagship smartphone class
public class FlagshipSmartphone extends Smartphone {
    private int cameraMp;
    private boolean has5G;

    public FlagshipSmartphone() {
    }
    // Full constructor: passes common fields to the parent class Smartphone and sets the camera and 5G capability.
    public FlagshipSmartphone(long id, Brand brand, String model, double price, int releaseYear,
                              String os, int ramGb, int storageGb, int cameraMp, boolean has5G) {
        super(id, brand, model, price, releaseYear, os, ramGb, storageGb);
        this.cameraMp = cameraMp;
        this.has5G = has5G;
    }
    // Returns the name of the phone type, for reference against the `phone_types` directory in the database.
    @Override
    public String getPhoneTypeName() {
        return "FlagshipSmartphone";
    }

    public int getCameraMp() { return cameraMp; }
    public void setCameraMp(int cameraMp) { this.cameraMp = cameraMp; }

    public boolean isHas5G() { return has5G; }
    public void setHas5G(boolean has5G) { this.has5G = has5G; }
    // Generates a string containing all the specifications of the flagship smartphone, formatted for convenient console output
    @Override
    public String toString() {
        return "FlagshipSmartphone{id=" + getId() + ", brand=" + getBrand() + ", model='" + getModel() +
                "', price=" + getPrice() + ", year=" + getReleaseYear() +
                ", os='" + getOs() + "', ram=" + getRamGb() + "GB, storage=" + getStorageGb() +
                "GB, camera=" + cameraMp + "MP, 5G=" + has5G + "}";
    }
}