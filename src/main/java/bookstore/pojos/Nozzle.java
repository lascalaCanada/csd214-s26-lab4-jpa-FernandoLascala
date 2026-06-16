package bookstore.pojos;

import bookstore.entities.NozzleEntity;
import java.util.Scanner;

public class Nozzle extends PrinterItem implements SaleableItem {
    // Unique field for nozzle components
    private double diameter;

    /*
     * CONSTRUCTORS
     */

    // Empty Constructor
    public Nozzle() {
        super();
    }

    // Full constructor passing values up the three levels of inheritance
    public Nozzle(String title, double price, int copies, double diameter, String brand) {
        super(title, price, copies, brand);
        this.diameter = diameter;
    }

    /*
     * GETTERS AND SETTERS
     */

    // Getter for diameter
    public double getDiameter() {
        return diameter;
    }

    // Setter for diameter
    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    // Overriding initialize to process parent setup before local data input
    @Override
    public void initialize(Scanner input) {
        super.initialize(input);
        System.out.print("Enter Nozzle Diameter (e.g., 0.4, 0.6): ");
        this.diameter = Double.parseDouble(input.nextLine());
    }

    /**
     * Converts a database NozzleEntity into a domain Nozzle POJO.
     * @param entity The database entity to convert.
     * @return A populated Nozzle object, or null if the entity is null.
     */
    public static Nozzle fromEntity(bookstore.entities.NozzleEntity entity) {
        if (entity == null) {
            return null;
        }

        // Instantiate using the full constructor matching the architecture sequence
        Nozzle nozzle = new Nozzle(
                entity.getTitle(),
                entity.getPrice(),
                entity.getCopies(),
                entity.getDiameter(),
                entity.getBrand()
        );

        // CRITICAL: Pass the database primary key ID to the domain object
        nozzle.setDbId(entity.getId());
        return nozzle;
    }

    /**
     * Converts this domain Nozzle POJO back into a database NozzleEntity.
     * @return A populated NozzleEntity object ready for JPA operations.
     */
    public bookstore.entities.NozzleEntity toEntity() {
        bookstore.entities.NozzleEntity entity = new bookstore.entities.NozzleEntity();
        entity.setId(this.getDbId());

        // Map inheritance fields from parent levels
        entity.setTitle(this.getTitle());
        entity.setPrice(this.getPrice());
        entity.setCopies(this.getCopies());
        entity.setBrand(this.getBrand());

        // Map the unique field for Nozzle
        entity.setDiameter(this.getDiameter());

        return entity;
    }

    // Overriding edit to enable modification of all fields down the pipeline
    @Override
    public void edit(Scanner input) {
        super.edit(input);
        System.out.print("Enter New Nozzle Diameter [" + this.diameter + "]: ");
        String line = input.nextLine();
        if (!line.trim().isEmpty()) {
            this.diameter = Double.parseDouble(line);
        }
    }

    // Polymorphic sales execution tracking inventory updates
    @Override
    public void sellItem() {
        if (getCopies() > 0) {
            System.out.println("Processing sale for Nozzle brand " + getBrand() + " (Size: " + diameter + "mm)...");
            setCopies(getCopies() - 1);
        } else {
            System.out.println("Error: Out of stock for this nozzle item.");
        }
    }

    // Identity method providing explicit representation including super attributes
    @Override
    public String toString() {
        return super.toString() + ", Type: Nozzle, Diameter: " + diameter + "mm";
    }

    /*
     * Equals - Validates item identity based on the business key UUID (productId) to ensure logical identity stability.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Nozzle other = (Nozzle) obj;
        String thisProductId = this.getProductId(); // Inherited from parent class
        String otherProductId = other.getProductId();

        if (thisProductId == null) {
            return otherProductId == null;
        }
        return thisProductId.equals(otherProductId);
    }

    // HashCode - Combined math generation based on the business key attribute (productId)
    @Override
    public int hashCode() {
        String productId = getProductId();
        return (productId != null) ? productId.hashCode() : 0;
    }
}