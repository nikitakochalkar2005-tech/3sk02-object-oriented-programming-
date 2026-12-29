public class ProceduralSecurityDemo {

    public static void main(String[] args) {
        ProceduralSecurityDemo demo = new ProceduralSecurityDemo();
        demo.authenticateUser("username", "password");
        demo.validateData("inputData");
    }

    // Method to demonstrate user authentication
    public void authenticateUser(String username, String password) {
        // Placeholder for authentication logic
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("User authenticated successfully.");
        } else {
            System.out.println("Authentication failed. Invalid username or password.");
        }
    }

    // Method to demonstrate data validation
    public void validateData(String data) {
        // Placeholder for data validation logic
        if (data != null && !data.isEmpty()) {
            System.out.println("Data is valid.");
        } else {
            System.out.println("Data validation failed. Input cannot be null or empty.");
        }
    }
}