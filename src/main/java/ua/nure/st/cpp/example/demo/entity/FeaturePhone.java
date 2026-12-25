package ua.nure.st.cpp.example.demo.entity;
// Feature phone category
public class FeaturePhone extends MobilePhone {
    private int batteryMah;
    private boolean hasFlashlight;

    public FeaturePhone() {
    }
    // Full constructor: passes common fields to the parent class MobilePhone and sets the battery and flashlight.
    public FeaturePhone(long id, Brand brand, String model, double price, int releaseYear,
                        int batteryMah, boolean hasFlashlight) {
        super(id, brand, model, price, releaseYear);
        this.batteryMah = batteryMah;
        this.hasFlashlight = hasFlashlight;
    }
    // Returns the name of the phone type, for reference against the `phone_types` directory in the database.
    @Override
    public String getPhoneTypeName() {
        return "FeaturePhone";
    }

    public int getBatteryMah() { return batteryMah; }
    public void setBatteryMah(int batteryMah) { this.batteryMah = batteryMah; }

    public boolean isHasFlashlight() { return hasFlashlight; }
    public void setHasFlashlight(boolean hasFlashlight) { this.hasFlashlight = hasFlashlight; }
    // Generates a string containing all the specifications of a feature phone, suitable for convenient output to the console
    @Override
    public String toString() {
        return "FeaturePhone{id=" + getId() + ", brand=" + getBrand() + ", model='" + getModel() +
                "', price=" + getPrice() + ", year=" + getReleaseYear() +
                ", battery=" + batteryMah + "mAh, flashlight=" + hasFlashlight + "}";
    }
}