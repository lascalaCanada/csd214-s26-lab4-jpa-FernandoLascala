package bookstore.pojos;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess;

import java.util.Scanner;

/**
 * Base abstract class representing a generic 3D printing inventory item.
 * This class serves as the POJO layer for console user input management.
 */
public abstract class PrinterItem extends Product {
    private String title;
    private double price;
    private int copies;
    private String brand;

    /**
     * Default no-arg constructor required for standard object instantiation.
     */
    public PrinterItem() {
    }

    /**
     * Overloaded constructor to initialize all base shared fields of a 3D printing item.
     * @param title  The marketing title of the printing component
     * @param price  The unit selling price
     * @param copies The inventory stock count
     * @param brand  The hardware manufacturer brand
     */
    public PrinterItem(String title, double price, int copies, String brand) {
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

    /**
     * Interactive console initialization sequence to collect baseline item state.
     * @param input The active application scanner instance
     */
    public void initialize(Scanner input) {
        System.out.print("Enter Title: ");
        this.title = input.nextLine();
        System.out.print("Enter Price: ");
        this.price = Double.parseDouble(input.nextLine());
        System.out.print("Enter Copies: ");
        this.copies = Integer.parseInt(input.nextLine());
        System.out.print("Enter Brand: ");
        this.brand = input.nextLine();
    }

    /**
     * Inline configuration override sequence allowing partial record editing.
     * @param input The active application scanner instance
     */
    public void edit(Scanner input) {
        System.out.print("Enter New Title [" + this.title + "]: ");
        String line = input.nextLine();
        if (!line.trim().isEmpty()) this.title = line;

        System.out.print("Enter New Price [" + this.price + "]: ");
        line = input.nextLine();
        if (!line.trim().isEmpty()) this.price = Double.parseDouble(line);

        System.out.print("Enter New Copies [" + this.copies + "]: ");
        line = input.nextLine();
        if (!line.trim().isEmpty()) this.copies = Integer.parseInt(line);

        System.out.print("Enter New Brand [" + this.brand + "]: ");
        line = input.nextLine();
        if (!line.trim().isEmpty()) this.brand = line;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Price: $" + price + ", Copies: " + copies + ", Brand: " + brand;
    }
}