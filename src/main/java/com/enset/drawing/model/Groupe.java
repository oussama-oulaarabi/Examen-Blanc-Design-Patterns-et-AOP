package com.enset.drawing.model;

import java.util.ArrayList;
import java.util.List;

public class Groupe extends Figure {
    private String nom;
    private List<Figure> figures = new ArrayList<>();

    public Groupe(String nom) {
        super();
        this.nom = nom;
    }

    public void ajouter(Figure f) { figures.add(f); }
    public void supprimer(Figure f) { figures.remove(f); }
    public List<Figure> getFigures() { return figures; }
    public String getNom() { return nom; }

    @Override
    public double perimetre() {
        return figures.stream().mapToDouble(Figure::perimetre).sum();
    }

    @Override
    public double surface() {
        return figures.stream().mapToDouble(Figure::surface).sum();
    }

    @Override
    public String dessiner() {
        StringBuilder sb = new StringBuilder();
        sb.append("GROUPE '").append(nom).append("' #").append(id).append(" | ").append(getInfos()).append("\n");
        for (Figure f : figures) {
            sb.append("  ").append(f.dessiner().replace("\n", "\n  ")).append("\n");
        }
        sb.append("  >> Total groupe: perimetre=").append(String.format("%.2f", perimetre()))
          .append(" surface=").append(String.format("%.2f", surface()));
        return sb.toString();
    }
}
