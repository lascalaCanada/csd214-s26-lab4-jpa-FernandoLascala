package bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

/**
 * Concrete entity representing a 3D Printer Nozzle product.
 * It maps directly to the single-table product inheritance layout.
 */
@Entity
public class NozzleEntity extends PrinterEntity {

    @Column(name = "diameter", nullable = false, columnDefinition = "DOUBLE")
    private double diameter;

    @Column(name = "material", length = 30)
    private String material;

    /**
     * Required default constructor for Hibernate framework mapping framework execution.
     */
    public NozzleEntity() {
        super();
    }

    /**
     * Standard constructor to bind state across the database single-table schema fields.
     */
    public NozzleEntity(String productId, String title, double price, int copies, String brand, double diameter, String material) {
        super(productId, title, price, copies, brand);
        this.diameter = diameter;
        this.material = material;
    }

    // Getters and Setters
    public double getDiameter() { return diameter; }
    public void setDiameter(double diameter) { this.diameter = diameter; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
}