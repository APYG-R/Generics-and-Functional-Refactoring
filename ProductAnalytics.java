import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductAnalytics {
    private List<Product> productCatalog;

    public ProductAnalytics(List<Product> productCatalog) {
        this.productCatalog = productCatalog;
    }

    // TODO: Refactor เมธอดทั้งหมดด้านล่างนี้ให้ใช้ Stream API

    /**
     * ค้นหาสินค้าทั้งหมดในหมวดหมู่ที่กำหนด
     */
    public List<Product> findProductsByCategory(String category) {
        //โค้ดเก่า
        /* List<Product> results = new ArrayList<>();
        for (Product p : productCatalog) {
            if (p.category().equalsIgnoreCase(category)) {
                results.add(p);
            }
        }
        return results; */

        return productCatalog.stream()
        .filter(p -> p.category().equalsIgnoreCase(category))
        .collect(Collectors.toList());

    }

    /**
     * คืนค่า "ชื่อ" ของสินค้าทั้งหมดที่มีราคาต่ำกว่าที่กำหนด
     */
    public List<String> getProductNamesWithPriceLessThan(double maxPrice) {
        //โค้ดเก่า
        /* List<String> results = new ArrayList<>();
        for (Product p : productCatalog) {
            if (p.price() < maxPrice) {
                results.add(p.name());
            }
        } */

        return productCatalog.stream()
        .filter(p -> p.price() < maxPrice)
        .map(p -> p.name())
        .collect(Collectors.toList());
    }

    /**
     * คำนวณมูลค่ารวมของสต็อกสินค้าในหมวดหมู่ที่กำหนด
     */
    public double calculateTotalStockValueForCategory(String category) {
        //โค้ดเก่า
        /* double totalValue = 0.0;
        for (Product p : productCatalog) {
            if (p.category().equalsIgnoreCase(category)) {
                totalValue += p.price() * p.stock();
            }
        } */

        return productCatalog.stream()
        .filter(p -> p.category().equalsIgnoreCase(category))
        .map(p -> p.price() * p.stock())
        //sum : ค่าที่อยูตลอด like totalValue
        .reduce(0.0, (sum, value) -> sum + value);

        //u can use this too
        /*return productCatalog.stream()
        .filter(p -> p.category().equalsIgnoreCase(category))
        .map(p -> p.price() * p.stock())
        .sum(); */
    }

    /**
     * ตรวจสอบว่ามีสินค้าที่หมดสต็อก (stock = 0) หรือไม่
     */
    public boolean hasProductOutOfStock() {
        //โค้ดเก่า
        /* for (Product p : productCatalog) {
            if (p.stock() == 0) {
                return true;
            }
        }
        return false; */
        
        //any = true ถ้ามีอย่างน้อยหนึ่งที่ตรงเงื่อนไข but all = true ทุกตัวต้องตรงเงื่อนไข
        return productCatalog.stream()
        .anyMatch(p -> p.stock() == 0);

        //u can use this too
        /*return productCatalog.stream()
        .filter(p -> p.stock() == 0)
        .count() > 0 */
        
    }
}
