package com.enset.drawing.model;

import java.io.Serializable;

public abstract class Figure implements Observer, Serializable {
    private static final long serialVersionUID = 1L;
    private static long compteur = 0;
    protected long id;
    protected int epaisseurContour;
    protected int couleurContour;
    protected int couleurRemplissage;

    public Figure() {
        this.id = ++compteur;
        Parametrage.getInstance().addObserver(this);
        appliquerParametrage(Parametrage.getInstance());
    }

    private void appliquerParametrage(Parametrage p) {
        this.epaisseurContour = p.getEpaisseurContour();
        this.couleurContour = p.getCouleurContour();
        this.couleurRemplissage = p.getCouleurRemplissage();
    }

    @Override
    public void update(Parametrage parametrage) {
        appliquerParametrage(parametrage);
    }

    public long getId() { return id; }

    public abstract double perimetre();
    public abstract double surface();
    public abstract String dessiner();

    public String getInfos() {
        return String.format("Figure #%d | epaisseur=%d couleurC=%d couleurR=%d",
                id, epaisseurContour, couleurContour, couleurRemplissage);
    }
}
