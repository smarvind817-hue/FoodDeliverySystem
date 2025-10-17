import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class FoodItem {
    private int id;
    private String name;
    private double price;

    public FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return id + ". " + name + " - ₹" + String.format("%.2f", price);
    }
}

class Order {
    private ArrayList<FoodItem> cart = new ArrayList<>();

    public void addItem(FoodItem item) {
        cart.add(item);
    }

    public void clear() {
        cart.clear();
    }

    public ArrayList<FoodItem> getCart() {
        return cart;
    }

    public double getTotal() {
        double sum = 0;
        for (FoodItem f : cart)
            sum += f.getPrice();
        return sum;
    }

    public boolean isEmpty() {
        return cart.isEmpty();
    }
}

public class FoodDeliverySystem extends JFrame {
    private ArrayList<FoodItem> menu;
    private Order order;
    private JTextArea cartArea;
    private JLabel totalLabel;

    public FoodDeliverySystem() {
        setTitle("🍔 Online Food Delivery System");
        setSize(650, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        menu = new ArrayList<>();
        order = new Order();
        initializeMenu();

        // ----- Left Panel (Menu) -----
        JPanel menuPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));

        for (FoodItem f : menu) {
            JButton btn = new JButton(f.toString());
            btn.addActionListener(e -> addToCart(f));
            menuPanel.add(btn);
        }

        // ----- Right Panel (Cart) -----
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Your Cart"));

        cartArea = new JTextArea(10, 20);
        cartArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(cartArea);
        totalLabel = new JLabel("Total: ₹0.00", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        JButton checkoutBtn = new JButton("Checkout ✅");
        JButton clearBtn = new JButton("Clear Cart 🗑️");
        JButton exitBtn = new JButton("Exit 🚪");

        checkoutBtn.addActionListener(e -> checkout());
        clearBtn.addActionListener(e -> clearCart());
        exitBtn.addActionListener(e -> System.exit(0));

        buttonPanel.add(checkoutBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(exitBtn);

        cartPanel.add(scrollPane, BorderLayout.CENTER);
        cartPanel.add(totalLabel, BorderLayout.SOUTH);
        cartPanel.add(buttonPanel, BorderLayout.NORTH);

        add(menuPanel, BorderLayout.WEST);
        add(cartPanel, BorderLayout.CENTER);
    }

    private void initializeMenu() {
        menu.add(new FoodItem(1, "Pizza", 250));
        menu.add(new FoodItem(2, "Burger", 120));
        menu.add(new FoodItem(3, "Pasta", 180));
        menu.add(new FoodItem(4, "French Fries", 100));
        menu.add(new FoodItem(5, "Coffee", 80));
    }

    private void addToCart(FoodItem item) {
        order.addItem(item);
        updateCartDisplay();
        JOptionPane.showMessageDialog(this, item.getName() + " added to cart!");
    }

    private void updateCartDisplay() {
        cartArea.setText("");
        for (FoodItem f : order.getCart()) {
            cartArea.append(f.getName() + " - ₹" + String.format("%.2f", f.getPrice()) + "\n");
        }
        totalLabel.setText("Total: ₹" + String.format("%.2f", order.getTotal()));
    }

    private void clearCart() {
        order.clear();
        updateCartDisplay();
        JOptionPane.showMessageDialog(this, "Cart cleared!");
    }

    private void checkout() {
        if (order.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!");
            return;
        }
        JOptionPane.showMessageDialog(this, "✅ Order placed successfully!\nTotal: ₹" 
            + String.format("%.2f", order.getTotal()) + "\nThank you!");
        order.clear();
        updateCartDisplay();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FoodDeliverySystem().setVisible(true));
    }
}