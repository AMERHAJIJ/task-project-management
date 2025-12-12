import database.Database;

/**
 * TestDB - Simple test class to verify MySQL database connection
 * 
 * This class tests the Database.testConnection() method to ensure
 * the MySQL JDBC driver is properly configured and the database
 * connection can be established.
 */
public class TestDB {

    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("Testing MySQL Database Connection...");
        System.out.println("=".repeat(50));

        try {
            boolean isConnected = Database.testConnection();

            if (isConnected) {
                System.out.println("✅ SUCCESS: Database connection established!");
                System.out.println("   - MySQL JDBC driver loaded correctly");
                System.out.println("   - Connection to 'todo' database successful");
                System.out.println("   - Ready to run DAO operations");
            } else {
                System.out.println("❌ FAILED: Could not connect to database");
                System.out.println("   - Check if MySQL is running on localhost:3306");
                System.out.println("   - Verify database 'todo' exists");
                System.out.println("   - Check username/password (root/empty)");
            }
        } catch (Exception e) {
            System.out.println("❌ ERROR: Exception occurred during connection test");
            System.out.println("   Error message: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("=".repeat(50));
    }
}
