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
// Class InvoiceTest
public class InvoiceTest { // Begin Class InvoiceTest
    public static void main(String[] args) {
        
        Invoice invoice1 = new Invoice("1ERF", "WiFi Pineapple", 30, 98.00);
        Invoice invoice2 = new Invoice("5FRG", "Magic Mouse", 10, 102.00);
        
        // Create variable outInvoice to obtain Getter getInvoiceTotal
        double outInvoice = invoice1.getInvoiceTotal();
        
        // message: Detail invoice info + total
        System.out.printf("Item #: %s%n"
                + "Description: %s%n"
                + "Quantity: %d%n"
                + "Price-per-Item: %.2f%n"
                + "Invoice Total: %.2f%n",
                invoice1.getPartNumber(),
                invoice1.getPartDescription(),
                invoice1.getPurchaseQuantity(),
                invoice1.getPricePerItem(),
                outInvoice); 
    }
} // End Class InvoiceTest