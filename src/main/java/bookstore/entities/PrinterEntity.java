package bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

/**
 * Intermediate abstract entity representing the 3D printing product niche hierarchy.
 * It extends the root ProductEntity to leverage the single-table inheritance mapping.
 */
@Entity
public abstract class PrinterEntity extends ProductEntity {

    @Column(name = "title", length = 100, nullable = false)
    private String title;

    @Column(name = "price", nullable = false, columnDefinition = "DOUBLE")
    private double price;

    @Column(name = "copies", nullable = false)
    private int copies;

    @Column(name = "brand", length = 50, nullable = false)
    private String brand;

    /**
     * Default no-arg constructor required by the JPA specification for entity instantiation.
     */
    public PrinterEntity() {
        super();
    }

    /**
     * Overloaded constructor to initialize shared product state and intermediate niche attributes.
     */
    public PrinterEntity(String productId, String title, double price, int copies, String brand) {
        super(productId);
        this.title = title;
        this.price = price;
        this.copies = copies;
        this.brand = brand;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
}