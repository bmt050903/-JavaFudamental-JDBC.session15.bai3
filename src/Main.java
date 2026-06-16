import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ProductManager productManager = new ProductManager();
    static Map<String, Order> orders = new HashMap<>();

    public static void main(String[] args) {

        do {
            menu();
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    removeProduct();
                    break;
                case 3:
                    productManager.displayProducts();
                    break;
                case 4:
                    createOrder();
                    break;
                case 5:
                    addProductToOrder();
                    break;
                case 6:
                    displayOrder();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (true);
    }

    public static void menu() {
        System.out.println("============= MENU =============");
        System.out.println("1. Thêm sản phẩm");
        System.out.println("2. Xóa sản phẩm");
        System.out.println("3. Hiển thị sản phẩm");
        System.out.println("4. Tạo đơn hàng");
        System.out.println("5. Thêm sản phẩm vào đơn hàng");
        System.out.println("6. Hiển thị đơn hàng");
        System.out.println("0. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    public static void addProduct() {
        try {
            System.out.print("Id: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Tên: ");
            String name = sc.nextLine();

            System.out.print("Giá: ");
            double price = Double.parseDouble(sc.nextLine());

            productManager.addProduct(new Product(id, name, price));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void removeProduct() {
        try {
            System.out.print("Nhập id cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());

            productManager.removeProduct(id);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void createOrder() {
        System.out.print("Nhập mã đơn hàng: ");
        String orderCode = sc.nextLine();

        System.out.print("Nhập orderId: ");
        int orderId = Integer.parseInt(sc.nextLine());

        orders.put(orderCode, new Order(orderId));

        System.out.println("Tạo đơn hàng thành công");
    }

    public static void addProductToOrder() {
        try {
            System.out.print("Mã đơn hàng: ");
            String orderCode = sc.nextLine();

            Order order = orders.get(orderCode);

            if (order == null) {
                throw new IllegalArgumentException("Đơn hàng không tồn tại");
            }

            System.out.print("Nhập id sản phẩm: ");
            int productId = Integer.parseInt(sc.nextLine());

            Product product = productManager.findById(productId);

            if (product == null) {
                throw new IllegalArgumentException("Sản phẩm không tồn tại");
            }

            order.addProduct(product);
            System.out.println("Thêm sản phẩm vào đơn hàng thành công");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void displayOrder() {
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderCode = sc.nextLine();

            Order order = orders.get(orderCode);

            if (order == null) {
                throw new IllegalArgumentException("Đơn hàng không tồn tại");
            }

            System.out.println("Order ID: " + order.getOrderId());

            for (Product product : order.getProducts()) {
                System.out.println(product);
            }

            System.out.println("Tổng tiền: " + order.getTotal());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}