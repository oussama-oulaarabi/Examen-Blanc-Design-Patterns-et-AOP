package com.enset.drawing.model;

public class Rectangle extends Figure {
    private Point coinSupGauche;
    private double largeur;
    private double hauteur;

    public Rectangle(Point coinSupGauche, double largeur, double hauteur) {
        super();
        this.coinSupGauche = coinSupGauche;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public Point getCoinSupGauche() { return coinSupGauche; }
    public void setCoinSupGauche(Point coinSupGauche) { this.coinSupGauche = coinSupGauche; }
    public double getLargeur() { return largeur; }
    public void setLargeur(double largeur) { this.largeur = largeur; }
    public double getHauteur() { return hauteur; }
    public void setHauteur(double hauteur) { this.hauteur = hauteur; }

    @Override
    public double perimetre() {
        return 2 * (largeur + hauteur);
    }

    @Override
    public double surface() {
        return largeur * hauteur;
    }

    @Override
    public String dessiner() {
        return String.format("RECTANGLE #%d | coin=%s L=%.2f H=%.2f | perimetre=%.2f surface=%.2f | %s",
                id, coinSupGauche, largeur, hauteur, perimetre(), surface(), getInfos());
    }
}
