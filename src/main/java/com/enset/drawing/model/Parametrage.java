package com.enset.drawing.model;

import java.util.ArrayList;
import java.util.List;

public class Parametrage {
    private static final Parametrage INSTANCE = new Parametrage();

    private int epaisseurContour;
    private int couleurContour;
    private int couleurRemplissage;
    private List<Observer> observers = new ArrayList<>();

    private Parametrage() {
        this.epaisseurContour = 1;
        this.couleurContour = 0;       // noir
        this.couleurRemplissage = 0xFFFFFF; // blanc
    }

    public static Parametrage getInstance() { return INSTANCE; }

    public void addObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }

    public int getEpaisseurContour() { return epaisseurContour; }
    public int getCouleurContour() { return couleurContour; }
    public int getCouleurRemplissage() { return couleurRemplissage; }

    public void setEpaisseurContour(int epaisseurContour) {
        this.epaisseurContour = epaisseurContour;
        notifyObservers();
    }

    public void setCouleurContour(int couleurContour) {
        this.couleurContour = couleurContour;
        notifyObservers();
    }

    public void setCouleurRemplissage(int couleurRemplissage) {
        this.couleurRemplissage = couleurRemplissage;
        notifyObservers();
    }

    @Override
    public String toString() {
        return String.format("Parametrage{epaisseur=%d, contour=#%06X, remplissage=#%06X}",
                epaisseurContour, couleurContour, couleurRemplissage);
    }
}
