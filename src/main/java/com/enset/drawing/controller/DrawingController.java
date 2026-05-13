package com.enset.drawing.controller;

import com.enset.drawing.annotation.SecuredByRole;
import com.enset.drawing.auth.AuthService;
import com.enset.drawing.auth.UserSession;
import com.enset.drawing.model.*;
import com.enset.drawing.service.DrawingService;
import com.enset.drawing.strategy.TraiterDetaille;
import com.enset.drawing.strategy.TraiterStandard;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DrawingController {

    private final DrawingService drawingService;
    private final AuthService authService;

    public DrawingController(DrawingService drawingService, AuthService authService) {
        this.drawingService = drawingService;
        this.authService = authService;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestParam String username, @RequestParam String password) {
        boolean ok = authService.login(username, password);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("success", ok);
        if (ok) {
            res.put("user", username);
            res.put("roles", UserSession.getInstance().getCurrentUser().getRoles());
        } else {
            res.put("message", "Identifiants incorrects");
        }
        return res;
    }

    @PostMapping("/logout")
    public Map<String, Object> logout() {
        authService.logout();
        return Map.of("success", true, "message", "Deconnecte");
    }

    @GetMapping("/figures")
    @SecuredByRole(roles = {"ADMIN", "USER"})
    public Map<String, Object> getFigures() {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("figures", drawingService.getDessin().getFigures().stream()
                .map(Figure::dessiner).toList());
        res.put("total", drawingService.getDessin().getFigures().size());
        return res;
    }

    @PostMapping("/figures/cercle")
    @SecuredByRole(roles = {"ADMIN", "USER"})
    public Map<String, Object> addCercle(@RequestParam double x, @RequestParam double y,
                                          @RequestParam double rayon) {
        Cercle c = new Cercle(new Point(x, y), rayon);
        drawingService.ajouterFigure(c);
        return Map.of("message", "Cercle ajoute", "figure", c.dessiner());
    }

    @PostMapping("/figures/rectangle")
    @SecuredByRole(roles = {"ADMIN", "USER"})
    public Map<String, Object> addRectangle(@RequestParam double x, @RequestParam double y,
                                             @RequestParam double largeur, @RequestParam double hauteur) {
        Rectangle r = new Rectangle(new Point(x, y), largeur, hauteur);
        drawingService.ajouterFigure(r);
        return Map.of("message", "Rectangle ajoute", "figure", r.dessiner());
    }

    @GetMapping("/traiter")
    @SecuredByRole(roles = {"ADMIN"})
    public Map<String, Object> traiter() {
        return Map.of("resultat", drawingService.traiterDessin());
    }

    @PostMapping("/strategie/standard")
    @SecuredByRole(roles = {"ADMIN"})
    public Map<String, Object> setStrategieStandard() {
        drawingService.changerStrategie(new TraiterStandard());
        return Map.of("message", "Strategie standard activee");
    }

    @PostMapping("/strategie/detaille")
    @SecuredByRole(roles = {"ADMIN"})
    public Map<String, Object> setStrategieDetaillee() {
        drawingService.changerStrategie(new TraiterDetaille());
        return Map.of("message", "Strategie detaillee activee");
    }

    @PostMapping("/parametrage")
    public Map<String, Object> setParametrage(@RequestParam int epaisseur,
                                               @RequestParam int contour,
                                               @RequestParam int remplissage) {
        Parametrage p = Parametrage.getInstance();
        p.setEpaisseurContour(epaisseur);
        p.setCouleurContour(contour);
        p.setCouleurRemplissage(remplissage);
        return Map.of("message", "Parametrage mis a jour", "etat", p.toString());
    }

    @GetMapping("/parametrage")
    public Map<String, Object> getParametrage() {
        return Map.of("parametrage", Parametrage.getInstance().toString());
    }
}
