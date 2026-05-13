package com.enset.drawing.service;

import com.enset.drawing.annotation.SecuredByRole;
import com.enset.drawing.model.*;
import com.enset.drawing.strategy.ITraiter;
import com.enset.drawing.strategy.TraiterStandard;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class DrawingService {
    private Dessin dessin = new Dessin();

    public DrawingService() {
        dessin.setTraiter(new TraiterStandard());
    }

    @SecuredByRole(roles = {"ADMIN", "USER"})
    public void ajouterFigure(Figure f) {
        dessin.ajouterFigure(f);
    }

    @SecuredByRole(roles = {"ADMIN", "USER"})
    public void supprimerFigure(Figure f) {
        dessin.supprimerFigure(f);
    }

    @SecuredByRole(roles = {"ADMIN", "USER"})
    public String afficherDessin() {
        return dessin.afficherToutes();
    }

    @SecuredByRole(roles = {"ADMIN"})
    public String traiterDessin() {
        return dessin.traiter();
    }

    @SecuredByRole(roles = {"ADMIN"})
    public void changerStrategie(ITraiter nouvelleStrategie) {
        dessin.setTraiter(nouvelleStrategie);
    }

    @SecuredByRole(roles = {"ADMIN"})
    public void sauvegarder(String fichier) throws IOException {
        dessin.serialiser(fichier);
    }

    public Dessin getDessin() { return dessin; }
}
