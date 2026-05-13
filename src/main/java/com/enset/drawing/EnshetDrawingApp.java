package com.enset.drawing;

import com.enset.drawing.auth.AuthService;
import com.enset.drawing.auth.UserSession;
import com.enset.drawing.model.*;
import com.enset.drawing.service.DrawingService;
import com.enset.drawing.strategy.TraiterDetaille;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.Scanner;

@SpringBootApplication
@EnableAspectJAutoProxy
public class EnshetDrawingApp implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(EnshetDrawingApp.class);
    private final DrawingService drawingService;
    private final AuthService authService;

    public EnshetDrawingApp(DrawingService drawingService, AuthService authService) {
        this.drawingService = drawingService;
        this.authService = authService;
    }

    public static void main(String[] args) {
        SpringApplication.run(EnshetDrawingApp.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        log.info("=== ENSET Drawing App - Examen Blanc Design Pattern ===");

        while (!authService.isAuthenticated()) {
            System.out.print("\nUsername: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (authService.login(username, password)) {
                log.info("Bienvenue {} ! (roles: {})",
                        UserSession.getInstance().getCurrentUser().getUsername(),
                        UserSession.getInstance().getCurrentUser().getRoles());
            } else {
                log.warn("Identifiants incorrects");
            }
        }

        demoModel();
        demoObserver();
        demoComposite();
        demoStrategy();
        demoSecurite(scanner);
    }

    private void demoModel() {
        log.info("\n========== DEMO: Creation de figures ==========");
        Cercle c1 = new Cercle(new Point(0, 0), 5);
        Rectangle r1 = new Rectangle(new Point(1, 1), 4, 3);
        drawingService.ajouterFigure(c1);
        drawingService.ajouterFigure(r1);
        System.out.println(drawingService.afficherDessin());
    }

    private void demoObserver() {
        log.info("\n========== DEMO: Observer - Changement Parametrage ==========");
        Parametrage p = Parametrage.getInstance();
        p.setEpaisseurContour(3);
        p.setCouleurContour(0xFF0000);
        System.out.println(drawingService.afficherDessin());
        p.setEpaisseurContour(1);
        p.setCouleurContour(0);
        p.setCouleurRemplissage(0xFFFFFF);
    }

    private void demoComposite() {
        log.info("\n========== DEMO: Composite - Groupe de figures ==========");
        Groupe groupe = new Groupe("Formes Geometriques");
        groupe.ajouter(new Cercle(new Point(10, 10), 3));
        groupe.ajouter(new Rectangle(new Point(5, 5), 2, 2));
        Groupe sousGroupe = new Groupe("Sous-groupe");
        sousGroupe.ajouter(new Cercle(new Point(20, 20), 1));
        groupe.ajouter(sousGroupe);
        drawingService.ajouterFigure(groupe);
        System.out.println(drawingService.afficherDessin());
    }

    private void demoStrategy() {
        log.info("\n========== DEMO: Strategy - Changement d'algorithme ==========");
        System.out.println(drawingService.traiterDessin());
        drawingService.changerStrategie(new TraiterDetaille());
        System.out.println(drawingService.traiterDessin());
    }

    private void demoSecurite(Scanner scanner) {
        log.info("\n========== DEMO: Securite (AOP) ==========");
        try {
            authService.logout();
            log.info("Tentative d'acces sans authentification...");
            try {
                drawingService.afficherDessin();
            } catch (SecurityException e) {
                log.warn("Bloque: {}", e.getMessage());
            }

            authService.login("user", "user123");
            log.info("Connecte en tant que 'user'");
            drawingService.afficherDessin();
            log.info("Acces USER -> figure autorise");

            try {
                drawingService.traiterDessin();
            } catch (SecurityException e) {
                log.warn("Bloque: {}", e.getMessage());
            }

            authService.login("admin", "admin123");
            log.info("Connecte en tant que 'admin'");
            drawingService.traiterDessin();
            log.info("Acces ADMIN -> traiter autorise");
        } catch (Exception e) {
            log.error("Erreur: {}", e.getMessage());
        }
    }
}
