package bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

/**
 * Concrete entity representing a 3D Printing Filament product.
 * It inherits common printing attributes from PrinterEntity.
 */
@Entity
public class FilamentEntity extends PrinterEntity {

    @Column(name = "material_type", length = 30)
    private String materialType;

    @Column(name = "weight_grams")
    private int weightGrams;

    /**
     * Default no-arg constructor required by the JPA specification.
     */
    public FilamentEntity() {
        super();
    }

    /**
     * Overloaded constructor to initialize full filament state layer.
     */
    public FilamentEntity(String productId, String title, double price, int copies, String brand, String materialType, int weightGrams) {
        super(productId, title, price, copies, brand);
        this.materialType = materialType;
        this.weightGrams = weightGrams;
    }

    // Getters and Setters
    public String getMaterialType() { return materialType; }
    public void setMaterialType(String materialType) { this.materialType = materialType; }

    public int getWeightGrams() { return weightGrams; }
    public void setWeightGrams(int weightGrams) { this.weightGrams = weightGrams; }
}