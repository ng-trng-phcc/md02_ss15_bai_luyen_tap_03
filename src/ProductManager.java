import java.util.ArrayList;

public class ProductManager<T extends Product> {
    private ArrayList<T> productList;

    public ProductManager() {
        productList = new ArrayList<>();
    }

    // Thêm sản phẩm vào danh sách
    public void add(T product) {
        productList.add(product);
    }

    // Xóa sản phẩm theo id, ném exception nếu không tìm thấy
    public void removeById(int id) {
        boolean removed = productList.removeIf(p -> p.getId() == id);
        if (!removed) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm có ID " + id);
        }
    }

    // Tìm sản phẩm theo id
    public T findById(int id) {
        for (T p : productList) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy sản phẩm có ID " + id);
    }

    // Kiểm tra id đã tồn tại chưa
    public boolean existsById(int id) {
        for (T p : productList) {
            if (p.getId() == id) {
                return true;
            }
        }
        return false;
    }

    // Hiển thị tất cả sản phẩm
    public void displayAll() {
        if (productList.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống!");
            return;
        }
        for (T p : productList) {
            System.out.println(p);
        }
    }

    public ArrayList<T> getProductList() {
        return productList;
    }
}
