/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cfskinner.moduletwo;

/**
 *
 * @author coreyskinner
 * @date 1/23-1/25/2026
 */
// Class 'Invoice' 
public class Invoice {
    // INSTANCE VARIABLES 
    private String partNumber;
    private String partDescription;
    private int purchaseQuantity;
    private double pricePerItem;


    // 'Invoice' constructor, receives four parameters for objects of Invoice
    public Invoice(String partNumber, String partDescription, int purchaseQuantity, double pricePerItem) {

        this.partNumber = partNumber; // Assign partNumber to variable partNumber
        this.partDescription = partDescription; // Assign partDescription to variable partDescription

        if (purchaseQuantity >= 0) { // Validate input is greater than 0
            this.purchaseQuantity = purchaseQuantity; // VALIDATED, assign purchaseQuality to variable purchaseQuality
            } else {
                this.purchaseQuantity = 0; // Set value to 0 if assigned is less than 0 (negative numbers)
            }

        if (pricePerItem > 0.00){ // Validate input is greater than 0.
            this.pricePerItem = pricePerItem; // Assign pricePerItem to variable pricePerItem
            } else {
                this.pricePerItem = 0.00; // Default value for incorrect input
            }
    }

    public double getInvoiceTotal() {
        // Get total for final invoice
        double invoiceTotal = purchaseQuantity * pricePerItem; // Declare invoiceTotal variable
        return invoiceTotal;    
    }

    // Setters & Getters for all Invoice variables
    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartDescription(String partDescription) {
        this.partDescription = partDescription;
    }

    public String getPartDescription() {
        return partDescription;
    }

    public void setPurchaseQuantity(int purchaseQuantity) {
        if (purchaseQuantity >= 0) {
        this.purchaseQuantity = purchaseQuantity;
        }
    }

    public int getPurchaseQuantity() {
        return purchaseQuantity;
    }

    public void setPricePerItem(double pricePerItem) {
        this.pricePerItem = pricePerItem;
    }
    
    public double getPricePerItem() {
        return pricePerItem;
    }
}