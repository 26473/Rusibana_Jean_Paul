package _26473.q4;
import java.time.LocalDate;

public final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, LocalDate orderDate, double totalAmount,
                             LocalDate deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks, invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public String calculateTotal() {
        double calculatedTotal = getUnitPrice() * getQuantity();

        System.out.println("\n26473 - PROCUREMENT REPORT");
        System.out.println("=".repeat(50));
        System.out.println("Organization: 26473-" + getOrgName());
        System.out.println("Department: 26473-" + getDeptName());
        System.out.println("Supplier: 26473-" + getSupplierName());
        System.out.println("Supplier TIN: 26473-" + getSupplierTIN());
        System.out.println("Product: 26473-" + getProductName());
        System.out.println("Quantity: 26473-" + getQuantity());
        System.out.println("Unit Price: 26473-" + getUnitPrice());
        System.out.println("Calculated Total: 26473-" + calculatedTotal);
        System.out.println("PO Number: 26473-" + getPoNumber());
        System.out.println("Invoice No: 26473-" + getInvoiceNo());
        System.out.println("Invoice Amount: 26473-" + getInvoiceAmount());
        System.out.println("Inspection Status: 26473-" + getStatus());
        System.out.println("Summary: 26473-" + summary);
        System.out.println("Report Date: 26473-" + reportDate);
        System.out.println("=".repeat(50));
        return null;
    }
}