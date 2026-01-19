package tanpadi.notifier;

public class Main {
    public static void main(String[] args) {
        // Create UserService instance tanpa menyuntikkan apa-apa
        UserService userService = new UserService();

        // Register beberapa user
        userService.registerUser("John");
        System.out.println();

        userService.registerUser("Alice");
        System.out.println();

        userService.registerUser("Bob");
    }
}