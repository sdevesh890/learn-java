package object_date.objectclass;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Product{
    private String productId;
    private String productName;
    private LocalDate warranty;
    private LocalDate purchaseDate;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public LocalDate getWarranty() {
        return warranty;
    }

    public void setWarranty(LocalDate warranty) {
        this.warranty = warranty;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
}
public class DateDemo {
    static void main(String[] args) {
         Product p1 = new Product();
         p1.setPurchaseDate(LocalDate.now());
         p1.setWarranty(LocalDate.now().plus(355, ChronoUnit.DAYS));
        System.out.println(p1.getWarranty().getYear());
        System.out.println(p1.getWarranty().getMonthValue());

    }
}
