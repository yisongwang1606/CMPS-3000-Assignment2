import entity.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NotificationSystem {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        User user1 = new User("Alice", "admin", "premium", true, true, Arrays.asList("read", "write", "delete"));
        User user2 = new User("Bob", "editor", "basic", true, true, Arrays.asList("read", "write"));
        User user3 = new User("Charlie", "viewer", "basic", false, true, Arrays.asList("read"));
        User user4 = new User("Yisong", "editor", "basic", false, false, Arrays.asList("read", "write"));
        User user5 = new User("Eum", "admin", "basic", true, true, Arrays.asList("read", "write", "delete"));

        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
        users.add(user5);

        for (User user : users) {
            if (!user.isActive()) {
                System.out.println(user.getUsername() + " is inactive. Skipping notification.");
                System.out.println("==========================================================");
                continue;
            }

            if (user.isLoggedIn() && user.getRole().equals("admin") && user.getSubscriptionType().equals("basic")) {
                System.out.println("Notification sent to " + user.getUsername());
                System.out.println(user.getUsername()+" have permissions:");
                List<String> permissions = user.getPermissions();
                for (String permission : permissions) {
                    System.out.println(permission);
                }
                System.out.println("==========================================================");
            } else {
                System.out.println("No notification for " + user.getUsername());
                System.out.println("==========================================================");
            }
        }
    }
}
