package library.factory;

import library.model.AdminUser;
import library.model.RegularUser;
import library.model.User;

/**
 * Pattern 2/5 - Factory Pattern:
 * Creates User objects according to the selected user role.
 */
public class UserFactory {

    public static User createUser(String role, String id, String name) {
        if (role == null || id.isEmpty() || name.isEmpty()) {
            throw new IllegalArgumentException("All user fields (ID, Name, Role) are required.");
        }

        switch (role.trim().toLowerCase()) {
            case "admin":
                return new AdminUser(id, name);
            case "regular user":
            case "regular":
            case "user":
                return new RegularUser(id, name);
            default:
                throw new IllegalArgumentException("Unsupported user role: " + role);
        }
    }
}
