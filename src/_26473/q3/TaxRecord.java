package _26473.q3;
import java.time.LocalDate;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }

    public String computeTax() {
        double credits = 30000; // Tax credits
        double computedTax = (getSalary() * getRate()) - credits;

        System.out.println("\n26473 - TAX RECORD");
        System.out.println("=".repeat(50));
        System.out.println("Receipt No: 26473-" + receiptNo);
        System.out.println("Taxpayer: 26473-" + getTaxpayerName());
        System.out.println("TIN: 26473-" + getTin());
        System.out.println("Employee: 26473-" + getEmployeeName());
        System.out.println("Salary: 26473-" + getSalary());
        System.out.println("Tax Rate: 26473-" + (getRate() * 100) + "%");
        System.out.println("Tax Credits: 26473-" + credits);
        System.out.println("Computed Tax: 26473-" + computedTax);
        System.out.println("Total Tax Paid: 26473-" + totalTax);
        System.out.println("Month: 26473-" + getDeclarationMonth());
        System.out.println("=".repeat(50));
        return null;
    }
}