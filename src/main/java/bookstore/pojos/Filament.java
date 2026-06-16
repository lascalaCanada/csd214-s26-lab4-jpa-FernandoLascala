package bookstore.pojos;

import bookstore.entities.FilamentEntity;

import java.util.Scanner;

public class Filament extends PrinterItem implements SaleableItem {
    // Unique field for filament components
    private String materialType;


    /*
     * CONSTRUCTORS
    */

    // Empty Constructor
    public Filament() {
        super();
    }

    // Full constructor passing values up the three levels of inheritance
    public Filament(String title, double price, int copies, String brand, String materialType) {
        super(title, price, copies, brand);
        this.materialType = materialType;
    }

    /*
     * CONSTRUCTORS
     */

    // Getter for material type
    public String getMaterialType() {
        return materialType;
    }

    // Setter for material type
    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    // Overriding initialize to process parent setup before local data input
    @Override
    public void initialize(Scanner input) {
        super.initialize(input);
        System.out.print("Enter Material Type (e.g., PLA, ABS): ");
        this.materialType = input.nextLine();
    }


    /**
     * Converts a database FilamentEntity into a domain Filament POJO.
     * @param entity The database entity to convert.
     * @return A populated Filament object, or null if the entity is null.
     */
    public static Filament fromEntity(bookstore.entities.FilamentEntity entity) {
        if (entity == null) {
            return null;
        }

        // Instantiate using the full constructor: title, price, copies, brand, materialType
        Filament filament = new Filament(
                entity.getTitle(),
                entity.getPrice(),
                entity.getCopies(),
                entity.getBrand(),
                entity.getMaterialType()
        );

        // CRITICAL: Pass the database primary key ID to the domain object
        // filament.setId(entity.getId());
        filament.setDbId(entity.getId());
        return filament;
    }


    /**
     * Converts this domain Filament POJO back into a database FilamentEntity.
     * @return A populated FilamentEntity object ready for JPA operations.
     */
    public bookstore.entities.FilamentEntity toEntity() {
        bookstore.entities.FilamentEntity entity = new bookstore.entities.FilamentEntity();
        entity.setId(this.getDbId());

        // Map inheritance fields from parent levels
        entity.setTitle(this.getTitle());
        entity.setPrice(this.getPrice());
        entity.setCopies(this.getCopies());
        entity.setBrand(this.getBrand());

        // Map the unique field for Filament
        entity.setMaterialType(this.getMaterialType());

        return entity;
    }


    // Overriding edit to enable modification of all fields down the pipeline
    @Override
    public void edit(Scanner input) {
        super.edit(input);
        System.out.print("Enter New Material Type [" + this.materialType + "]: ");
        String line = input.nextLine();
        if (!line.trim().isEmpty()) {
            this.materialType = line;
        }
    }

    // Polymorphic sales execution tracking inventory updates
    @Override
    public void sellItem() {
        if (getCopies() > 0) {
            System.out.println("Processing sale for Filament brand " + getBrand() + " (" + materialType + ")...");
            setCopies(getCopies() - 1);
        } else {
            System.out.println("Error: Out of stock for this filament item.");
        }
    }

    // Identity method providing explicit representation including super attributes
    @Override
    public String toString() {
        return super.toString() + ", Type: Filament, Material: " + materialType;
    }

    /*
     * Equals - Validates item identity based on the business key UUID (productId) to ensure logical identity stability.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Filament other = (Filament) obj;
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