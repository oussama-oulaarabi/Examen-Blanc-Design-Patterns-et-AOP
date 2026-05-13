package com.enset.drawing.auth;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {
    private Map<String, Utilisateur> users = new ConcurrentHashMap<>();

    public AuthService() {
        users.put("admin", new Utilisateur("admin", "admin123", Set.of("ADMIN", "USER")));
        users.put("user", new Utilisateur("user", "user123", Set.of("USER")));
    }

    public boolean login(String username, String password) {
        Utilisateur user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            UserSession.getInstance().login(user);
            return true;
        }
        return false;
    }

    public void logout() {
        UserSession.getInstance().logout();
    }

    public boolean isAuthenticated() {
        return UserSession.getInstance().isAuthenticated();
    }
}
