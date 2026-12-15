package com.mycompany.mavenproject;
import java.util.*;
public class PermissionChecker {
    private MetroDatabase db;

    public PermissionChecker(MetroDatabase db) {
        this.db = db;
    }

    public boolean LoggedIn() {
        User current = db.getCurrentUser();
        if (current == null || !current.isLoggedIn()) {
            return false;
        }
        return true;
    }

    public void requireAdmin() {
      if (!LoggedIn()) {
          throw new SecurityException("Access denied, you must log in first");
      }
          if (!(db.getCurrentUser() instanceof Admin)) {
              throw new SecurityException("Access denied, must be an admin ");
      }

    }

    public void requireStaff() {
        if (!LoggedIn()) {
            throw new SecurityException("Access denied, you must log in first");
        }
           if (!(db.getCurrentUser() instanceof Staff)) {
               throw new SecurityException("Access denied, must be a Staff member ");

           }
    }
}