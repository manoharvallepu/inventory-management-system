import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class InventoryManagement {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. View All Products");
            System.out.println("2. Add New Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Record Sale");
            System.out.println("5. View Sales History");
            System.out.println("6. Total Revenue");
            System.out.println("7. Low Stock Products");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> viewProducts(false);
                    case 2 -> addProduct();
                    case 3 -> updateStock();
                    case 4 -> recordSale();
                    case 5 -> viewSales();
                    case 6 -> totalRevenue();
                    case 7 -> viewProducts(true);
                    case 8 -> {
                        System.out.println("Thank you!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void viewProducts(boolean lowStock)
            throws SQLException {

        String sql = "SELECT * FROM products";

        if (lowStock) {
            sql += " WHERE stock_quantity <= 10";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-5s %-25s %-18s %-12s %-8s%n",
                    "ID", "Product", "Category", "Price", "Stock");

            while (rs.next()) {
                System.out.printf("%-5d %-25s %-18s %-12.2f %-8d%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getBigDecimal("price"),
                        rs.getInt("stock_quantity"));
            }
        }
    }

    private static void addProduct() throws SQLException {

        System.out.print("Product name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Category: ");
        String category = scanner.nextLine().trim();

        System.out.print("Price: ");
        BigDecimal price = new BigDecimal(scanner.nextLine());

        System.out.print("Stock quantity: ");
        int stock = Integer.parseInt(scanner.nextLine());

        if (name.isEmpty() || price.signum() < 0 || stock < 0) {
            System.out.println("Invalid product details.");
            return;
        }

        String sql = "INSERT INTO products "
                + "(product_name, category, price, stock_quantity) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setBigDecimal(3, price);
            ps.setInt(4, stock);
            ps.executeUpdate();

            System.out.println("Product added successfully!");
        }
    }

    private static void updateStock() throws SQLException {

        System.out.print("Product ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("New stock quantity: ");
        int stock = Integer.parseInt(scanner.nextLine());

        if (stock < 0) {
            System.out.println("Stock cannot be negative.");
            return;
        }

        String sql = "UPDATE products SET stock_quantity = ? "
                + "WHERE product_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, stock);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Product not found.");
            }
        }
    }

    private static void recordSale() throws SQLException {

        System.out.print("Product ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Quantity sold: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {
                String select = "SELECT price, stock_quantity "
                        + "FROM products WHERE product_id = ? FOR UPDATE";

                BigDecimal price;
                int stock;

                try (PreparedStatement ps = conn.prepareStatement(select)) {
                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            System.out.println("Product not found.");
                            conn.rollback();
                            return;
                        }

                        price = rs.getBigDecimal("price");
                        stock = rs.getInt("stock_quantity");
                    }
                }

                if (quantity > stock) {
                    System.out.println("Insufficient stock!");
                    conn.rollback();
                    return;
                }

                BigDecimal total = price.multiply(
                        BigDecimal.valueOf(quantity));

                String insert = "INSERT INTO sales "
                        + "(product_id, quantity, total_amount) "
                        + "VALUES (?, ?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(insert)) {
                    ps.setInt(1, id);
                    ps.setInt(2, quantity);
                    ps.setBigDecimal(3, total);
                    ps.executeUpdate();
                }

                String update = "UPDATE products "
                        + "SET stock_quantity = stock_quantity - ? "
                        + "WHERE product_id = ?";

                try (PreparedStatement ps = conn.prepareStatement(update)) {
                    ps.setInt(1, quantity);
                    ps.setInt(2, id);
                    ps.executeUpdate();
                }

                conn.commit();

                System.out.println("Sale recorded successfully!");
                System.out.println("Total amount: $" + total);

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    private static void viewSales() throws SQLException {

        String sql = "SELECT s.sale_id, p.product_name, "
                + "s.quantity, s.total_amount, s.sale_date "
                + "FROM sales s JOIN products p "
                + "ON s.product_id = p.product_id "
                + "ORDER BY s.sale_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-8s %-25s %-10s %-12s %-25s%n",
                    "Sale ID", "Product", "Quantity", "Total", "Date");

            while (rs.next()) {
                System.out.printf("%-8d %-25s %-10d %-12.2f %-25s%n",
                        rs.getInt("sale_id"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getBigDecimal("total_amount"),
                        rs.getTimestamp("sale_date"));
            }
        }
    }

    private static void totalRevenue() throws SQLException {

        String sql = "SELECT COALESCE(SUM(total_amount), 0) "
                + "AS revenue FROM sales";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                System.out.printf("Total Revenue: $%.2f%n",
                        rs.getBigDecimal("revenue"));
            }
        }
    }
}