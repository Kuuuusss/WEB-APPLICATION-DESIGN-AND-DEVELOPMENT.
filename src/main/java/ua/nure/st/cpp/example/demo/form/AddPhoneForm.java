package ua.nure.st.cpp.example.demo.form;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ua.nure.st.cpp.example.demo.entity.Brand;
import ua.nure.st.cpp.example.demo.entity.BudgetSmartphone;
import ua.nure.st.cpp.example.demo.entity.FeaturePhone;
import ua.nure.st.cpp.example.demo.entity.FlagshipSmartphone;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;

public class AddPhoneForm {

    @NotBlank(message = "Please select a phone type")
    private String phoneType = "FlagshipSmartphone"; // FlagshipSmartphone, BudgetSmartphone, FeaturePhone

    private int brandId;

    @NotBlank(message = "Brand name is required")
    private String brandName;

    private String brandCountry = "Unknown";

    @NotBlank(message = "Model name is required")
    private String model;

    @NotNull(message = "Price is required")
    @Min(value = 1, message = "Price must be greater than 0")
    private Double price;

    @Min(value = 1990, message = "Release year must be 1990 or later")
    private int releaseYear = 2024;

    // Fields for Smartphone (Flagship / Budget)
    private String os = "Android";
    private int ramGb = 8;
    private int storageGb = 128;
    private int cameraMp = 50;
    private boolean has5G = true;

    // Fields for FeaturePhone
    private int batteryMah = 1500;
    private boolean hasFlashlight = true;

    public MobilePhone toEntity() {
        Brand brand = new Brand(brandId, brandName, brandCountry);
        return switch (phoneType) {
            case "BudgetSmartphone" -> new BudgetSmartphone(
                    0L, brand, model, price, releaseYear, os, ramGb, storageGb, cameraMp, has5G
            );
            case "FeaturePhone" -> new FeaturePhone(
                    0L, brand, model, price, releaseYear, batteryMah, hasFlashlight
            );
            default -> new FlagshipSmartphone(
                    0L, brand, model, price, releaseYear, os, ramGb, storageGb, cameraMp, has5G
            );
        };
    }

    public String getPhoneType() { return phoneType; }
    public void setPhoneType(String phoneType) { this.phoneType = phoneType; }

    public int getBrandId() { return brandId; }
    public void setBrandId(int brandId) { this.brandId = brandId; }

    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }

    public String getBrandCountry() { return brandCountry; }
    public void setBrandCountry(String brandCountry) { this.brandCountry = brandCountry; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public String getOs() { return os; }
    public void setOs(String os) { this.os = os; }

    public int getRamGb() { return ramGb; }
    public void setRamGb(int ramGb) { this.ramGb = ramGb; }

    public int getStorageGb() { return storageGb; }
    public void setStorageGb(int storageGb) { this.storageGb = storageGb; }

    public int getCameraMp() { return cameraMp; }
    public void setCameraMp(int cameraMp) { this.cameraMp = cameraMp; }

    public boolean isHas5G() { return has5G; }
    public void setHas5G(boolean has5G) { this.has5G = has5G; }

    public int getBatteryMah() { return batteryMah; }
    public void setBatteryMah(int batteryMah) { this.batteryMah = batteryMah; }

    public boolean isHasFlashlight() { return hasFlashlight; }
    public void setHasFlashlight(boolean hasFlashlight) { this.hasFlashlight = hasFlashlight; }
}