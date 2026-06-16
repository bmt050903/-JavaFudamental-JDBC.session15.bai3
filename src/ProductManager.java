import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Thêm sản phẩm thành công");
    }

    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public void removeProduct(int id) {
        Product product = findById(id);

        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không tồn tại");
        }

        products.remove(product);
        System.out.println("Xóa thành công");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }

        products.forEach(System.out::println);
    }
}