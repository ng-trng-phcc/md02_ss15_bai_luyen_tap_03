import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductManager<Product> productManager = new ProductManager<>();
    private static final Map<String, Order> orderMap = new HashMap<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n------------------------ MENU ------------------------");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("------------------------------------------------------");
            System.out.print("Chọn chức năng: ");
            choice = getIntInput();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    removeProduct();
                    break;
                case 3:
                    displayProducts();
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
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    // 1. Thêm sản phẩm
    private static void addProduct() {
        System.out.println("\n--- Thêm sản phẩm ---");

        int id;
        while (true) {
            try {
                System.out.print("Nhập ID sản phẩm: ");
                id = Integer.parseInt(scanner.nextLine().trim());
                if (productManager.existsById(id)) {
                    System.out.println("ID đã tồn tại! Vui lòng nhập ID khác.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            }
        }

        System.out.print("Nhập tên sản phẩm: ");
        String name = scanner.nextLine().trim();

        double price = 0;
        while (true) {
            try {
                System.out.print("Nhập giá sản phẩm: ");
                price = Double.parseDouble(scanner.nextLine().trim());
                if (price < 0) {
                    throw new IllegalArgumentException("Giá không thể âm!");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        Product product = new Product(id, name, price);
        productManager.add(product);
        System.out.println("Sản phẩm đã được thêm thành công!");
    }

    // 2. Xóa sản phẩm
    private static void removeProduct() {
        System.out.println("\n--- Xóa sản phẩm ---");
        try {
            System.out.print("Nhập ID sản phẩm cần xóa: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            productManager.removeById(id);
            System.out.println("Sản phẩm đã được xóa thành công!");
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 3. Hiển thị sản phẩm
    private static void displayProducts() {
        System.out.println("\n--- Danh sách sản phẩm ---");
        productManager.displayAll();
    }

    // 4. Tạo đơn hàng
    private static void createOrder() {
        System.out.println("\n--- Tạo đơn hàng ---");
        try {
            System.out.print("Nhập mã đơn hàng: ");
            int orderId = Integer.parseInt(scanner.nextLine().trim());
            String key = String.valueOf(orderId);

            if (orderMap.containsKey(key)) {
                System.out.println("Mã đơn hàng đã tồn tại!");
                return;
            }

            Order order = new Order(orderId);
            orderMap.put(key, order);
            System.out.println("Đơn hàng đã được tạo thành công!");
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số!");
        }
    }

    // 5. Thêm sản phẩm vào đơn hàng
    private static void addProductToOrder() {
        System.out.println("\n--- Thêm sản phẩm vào đơn hàng ---");
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderKey = scanner.nextLine().trim();

            Order order = orderMap.get(orderKey);
            if (order == null) {
                throw new IllegalArgumentException("Không tìm thấy đơn hàng có mã " + orderKey);
            }

            System.out.print("Nhập ID sản phẩm: ");
            int productId = Integer.parseInt(scanner.nextLine().trim());
            Product product = productManager.findById(productId);

            order.addProduct(product);
            System.out.println("Đã thêm sản phẩm vào đơn hàng thành công!");
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 6. Hiển thị đơn hàng
    private static void displayOrder() {
        System.out.println("\n--- Hiển thị đơn hàng ---");
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderKey = scanner.nextLine().trim();

            Order order = orderMap.get(orderKey);
            if (order == null) {
                throw new IllegalArgumentException("Không tìm thấy đơn hàng có mã " + orderKey);
            }

            System.out.println(order);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Helper: đọc số nguyên từ bàn phím (cho menu)
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số: ");
            }
        }
    }
}
