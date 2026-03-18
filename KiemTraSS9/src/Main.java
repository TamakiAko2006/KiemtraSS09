import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract void displayInfo();
}

class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.println("Physical Product: " + name + " (ID: " + id + ", Price: $" + price + ", Weight: " + weight + "kg)");
    }
}

public class Main {
    static List<Product> products = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.println("-----------------------------------------------------------------------");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }
}

static void addProduct() {
    Scanner sc = new Scanner(System.in);

    System.out.print("chọn loại sản phẩm: ");
    System.out.println("1. Sản phẩm vật lý");
    System.out.println("2. Sản phẩm kỹ thuật số");
    System.out.println("Lưa chọn của bạn: ");
    int type = Integer.parseInt(sc.nextLine());

    System.out.println("Nhập ID sản phẩm: ");
    String id = sc.nextLine();
    System.out.println("Nhập tên sản phẩm: ");
    String name = sc.nextLine();
    System.out.println("Nhập giá sản phẩm: ");
    double price = Double.parseDouble(sc.nextLine());

    if (type == 1) {
        System.out.println("Nhập trọng lượng sản phẩm (kg): ");
        double weight = Double.parseDouble(sc.nextLine());
        products.add(new PhysicalProduct(id, name, price, weight));
    } else if (type == 2) {
        System.out.println("Nhập dung lượng sản phẩm (GB): ");
        double size = Double.parseDouble(sc.nextLine());
        products.add(new DigitalProduct(id, name, price, size));
    } else {
        System.out.println("Lựa chọn không hợp lệ!");
    }
}

static void displayProducts() {
    if (products.isEmpty()) {
        System.out.println("Không có sản phẩm nào!");
    } else {
        for (Product product : products) {
            product.displayInfo();
        }
    }
}

static void updateProduct() {
    System.out.println("Nhập ID sản phẩm cần cập nhật: ");
    String id = sc.nextLine();
    Product productToUpdate = null;

    for (Product product : products) {
        if (product.getId().equals(id)) {
            productToUpdate = product;
            break;
        }
    }

    if (productToUpdate != null) {
        System.out.println("Nhập tên mới cho sản phẩm: ");
        String newName = sc.nextLine();
        System.out.println("Nhập giá mới cho sản phẩm: ");
        double newPrice = Double.parseDouble(sc.nextLine());

        productToUpdate.setName(newName);
        productToUpdate.setPrice(newPrice);
        System.out.println("Cập nhật sản phẩm thành công!");
    } else {
        System.out.println("Không tìm thấy sản phẩm với ID: " + id);
    }
}

static void deleteProduct() {
    System.out.println("Nhập ID sản phẩm cần xoá: ");
    String id = sc.nextLine();
    Product productToDelete = null;

    for (Product product : products) {
        if (product.getId().equals(id)) {
            productToDelete = product;
            break;
        }
    }

    if (productToDelete != null) {
        products.remove(productToDelete);
        System.out.println("Xoá sản phẩm thành công!");
    } else {
        System.out.println("Không tìm thấy sản phẩm với ID: " + id);
    }
}
