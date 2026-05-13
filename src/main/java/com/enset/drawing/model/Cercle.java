package com.enset.drawing.model;

public class Cercle extends Figure {
    private Point centre;
    private double rayon;

    public Cercle(Point centre, double rayon) {
        super();
        this.centre = centre;
        this.rayon = rayon;
    }

    public Point getCentre() { return centre; }
    public void setCentre(Point centre) { this.centre = centre; }
    public double getRayon() { return rayon; }
    public void setRayon(double rayon) { this.rayon = rayon; }

    @Override
    public double perimetre() {
        return 2 * Math.PI * rayon;
    }

    @Override
    public double surface() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public String dessiner() {
        return String.format("CERCLE #%d | centre=%s rayon=%.2f | perimetre=%.2f surface=%.2f | %s",
                id, centre, rayon, perimetre(), surface(), getInfos());
    }
}
