// Owner: Nicole

import java.time.LocalDate;

// INHERITANCE: SolarPanel IS-A Product
class SolarPanel extends Product {

    // >> The extra field that only solar panels have
    private int wattage;

    public SolarPanel(String productId, String name, double unitPrice, int quantity,
                      int reorderLevel, String supplierId,
                      LocalDate warrantyEndDate, LocalDate expiryDate, int wattage) {
        // >> Product stores and validates the shared fields
        super(productId, name, unitPrice, quantity, reorderLevel,
                supplierId, warrantyEndDate, expiryDate);
        setWattage(wattage);
    }

    public int getWattage() {
        return wattage;
    }

    public void setWattage(int wattage) {
        if (wattage <= 0) {
            throw new InventoryException("Wattage must be greater than zero.");
        }
        this.wattage = wattage;
    }

    @Override
    public String getCategory() {
        return "Solar Panel";
    }

    @Override
    public String getSpecification() {
        return wattage + "W";
    }

    @Override
    public String getSpecificationValue() {
        return String.valueOf(wattage);
    }

    @Override
    public void setSpecification(String value) {
        try {
            // >> Text to number; bad text becomes an InventoryException
            setWattage(Integer.parseInt(value.trim()));
        } catch (NumberFormatException error) {
            throw new InventoryException("Wattage must be a whole number.");
        }
    }

    @Override
    public double calculateStorageRisk() {
        // >> Panels above 600 W are riskier to store
        if (wattage > 600) {
            return 2.0;
        }
        return 1.0;
    }
}
