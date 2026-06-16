package bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

/**
 * Concrete entity representing a 3D Printing Nozzle product.
 * It inherits common printing attributes from PrinterEntity.
 */
@Entity
public class NozzleEntity extends PrinterEntity {

    @Column(name = "diameter", nullable = true)
    private Double diameter; // Using Double wrapper to allow NULL values in SINGLE_TABLE inheritance

    @Column(name = "material", length = 30)
    private String material;

    /**
     * Default no-arg constructor required by the JPA specification.
     */
    public NozzleEntity() {
        super();
    }

    /**
     * Overloaded constructor to initialize full nozzle state layer.
     */
    public NozzleEntity(String productId, String title, double price, int copies, String brand, Double diameter, String material) {
        super(productId, title, price, copies, brand);
        this.diameter = diameter;
        this.material = material;
    }

    // Getters and Setters
    public Double getDiameter() {
        return diameter;
    }

    public void setDiameter(Double diameter) {
        this.diameter = diameter;
    }

}