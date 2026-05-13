package com.enset.drawing.auth;

public class UserSession {
    private static final UserSession INSTANCE = new UserSession();
    private Utilisateur currentUser;

    private UserSession() {}

    public static UserSession getInstance() { return INSTANCE; }

    public void login(Utilisateur user) { this.currentUser = user; }
    public void logout() { this.currentUser = null; }
    public boolean isAuthenticated() { return currentUser != null; }
    public Utilisateur getCurrentUser() { return currentUser; }

    public boolean hasRole(String role) {
        return isAuthenticated() && currentUser.hasRole(role);
    }
}
