package ex1;
import java.util.HashMap;
import java.util.Map;

class Product {
    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Customer {
    private String name;
    private String email;
    private String address;

    public Customer(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
}

class Order {
    private String orderId;
    private Customer customer;
    private Map<Product, Integer> products = new HashMap<>();
    private double total;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    public void addProduct(Product product, int quantity) {
        products.put(product, quantity);
    }

    public Map<Product, Integer> getProducts() {
        return products;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}

class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : order.getProducts().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            total += product.getPrice() * quantity;
        }
        return total;
    }
}

class OrderRepository {
    public void save(Order order) {
        System.out.println("Da luu don hang" + order.getOrderId());
    }
}

class EmailService {
    public void sendEmail(Order order) {
        System.out.println("Da gui email den " + order.getCustomer().getEmail() + ": Don hang " + order.getOrderId()
                + " da duoc tao");
    }
}

public class ex1 {
    public static void main(String[] args) {
        Product p1 = new Product("SP01", "Laptop", 15000000);
        Product p2 = new Product("SP02", "Chuot", 300000);
        System.out.println("Da them san pham SP01, SP02");

        Customer c1 = new Customer("Nguyen Van A", "a@example.com", "Ha Noi");
        System.out.println("Da them khach hang");

        Order order = new Order("ORD001", c1);
        order.addProduct(p1, 1);
        order.addProduct(p2, 2);
        System.out.println("Don hang ORD001 duoc tao");

        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        order.setTotal(total);
        System.out.println("Tong tien: " + (long) total);

        OrderRepository repository = new OrderRepository();
        repository.save(order);

        EmailService emailService = new EmailService();
        emailService.sendEmail(order);
    }
}
