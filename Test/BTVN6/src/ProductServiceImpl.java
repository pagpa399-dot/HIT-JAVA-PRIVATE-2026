import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductServivce{
    private List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product){
        if(product == null){
           throw new IllegalArgumentException("San pham khong hop le");
        }

        products.add(product);
        System.out.println("Thêm sản phẩm thành công");
    }

    @Override
    public Product findById(String id) {
        if(id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong de trong");
        }

        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }

        throw new IllegalArgumentException("Khong tim thay ma san pham: " + id);
    }

    @Override
    public void printProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }
}