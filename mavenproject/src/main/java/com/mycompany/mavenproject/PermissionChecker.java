import java.util.*;
public class PermissionChecker {
    private MetroDatabase db;

    public PermissionChecker(MetroDatabase db) {
        this.db = db;
    }

    public boolean LoggedIn() {
        User current = db.getCurrentUser();
        if (current == null || !current.isLoggedIn()) {
//            throw new SecurityException("Access denied, you must login first ");
            return false;
        }
        return true;
    }

    public boolean isAdmin() {
        LoggedIn();
        if (!(db.getCurrentUser() instanceof Admin)) {
//            throw new SecurityException("Access denied, must be an admin ");
            return false;
        }
        return true;
    }

    public boolean isStaff() {
        LoggedIn();
        if (!(db.getCurrentUser() instanceof Staff)) {
//            throw new SecurityException("Access denied, must be a Staff member ");
            return false;
        }
        return true;
    }
}