package entity;

import java.util.List;

public class User {
    String username;
    String role;
    String subscriptionType;
    boolean isLoggedIn;
    boolean isActive;
    List<String> permissions;

    public User(String username, String role, String subscriptionType, boolean isLoggedIn, boolean isActive, List<String> permissions) {
        this.username = username;
        this.role = role;
        this.subscriptionType = subscriptionType;
        this.isLoggedIn = isLoggedIn;
        this.isActive = isActive;
        this.permissions = permissions;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username=username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role=role;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }

    public void setSubscriptionType(String subscriptionType) {
        this.subscriptionType=subscriptionType;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn=loggedIn;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive=active;
    }

    public List<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<String> permissions) {
        this.permissions=permissions;
    }
}
