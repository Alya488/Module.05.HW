import java.util.ArrayList;
import java.util.List;

interface MyCloneable<T> {
    T clone();
}

class Product implements MyCloneable<Product> {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public Product clone() {
        return new Product(name, price, quantity);
    }

    public String toString() {
        return name +  price +  quantity;
    }
}

class Discount implements MyCloneable<Discount> {

    private String name;
    private double percent;

    public Discount(String name, double percent) {
        this.name = name;
        this.percent = percent;
    }

    public double applyDiscount(double total) {
        return total - (total * percent / 100);
    }

    public Discount clone() {
        return new Discount(name, percent);
    }

    public String toString() {
        return name + percent;
    }
}

class Order implements MyCloneable<Order> {

    private List<Product> products;
    private List<Discount> discounts;
    private double deliveryCost;
    private String paymentMethod;

    public Order() {
        products = new ArrayList<>();
        discounts = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void addDiscount(Discount discount) {
        discounts.add(discount);
    }

    public void setDeliveryCost(double deliveryCost) {
        this.deliveryCost = deliveryCost;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double calculateTotal() {
        double total = 0;

        for (Product p : products) {
            total += p.getTotalPrice();
        }

        for (Discount d : discounts) {
            total = d.applyDiscount(total);
        }

        total += deliveryCost;

        return total;
    }

    public Order clone() {
        Order newOrder = new Order();
        newOrder.deliveryCost = this.deliveryCost;
        newOrder.paymentMethod = this.paymentMethod;

        for (Product p : this.products) {
            newOrder.addProduct(p.clone());
        }

        for (Discount d : this.discounts) {
            newOrder.addDiscount(d.clone());
        }

        return newOrder;
    }

    public void printOrder() {
        System.out.println(paymentMethod);
        System.out.println(deliveryCost);
        System.out.println();
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println();
        for (Discount d : discounts) {
            System.out.println(d);
        }
        System.out.println(calculateTotal());
    }
}

public class Task_Prototype {
    public static void main(String[] args) {

        Order templateOrder = new Order();
        templateOrder.addProduct(new Product("product1", 100, 1));
        templateOrder.addProduct(new Product("product2", 100, 2));
        templateOrder.setDeliveryCost(100);
        templateOrder.addDiscount(new Discount("sale 10", 10));
        templateOrder.setPaymentMethod("Card");

        Order clonedOrder = templateOrder.clone();
        clonedOrder.setPaymentMethod("Cash");
        clonedOrder.addProduct(new Product("product3", 100, 1));

        System.out.println("1");
        templateOrder.printOrder();

        System.out.println("2");
        clonedOrder.printOrder();
    }
}