package com.enset.drawing.model;

import com.enset.drawing.strategy.ITraiter;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Dessin implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Figure> figures = new ArrayList<>();
    private transient ITraiter traiter;

    public Dessin() {}

    public void setTraiter(ITraiter traiter) { this.traiter = traiter; }
    public ITraiter getTraiter() { return traiter; }

    public void ajouterFigure(Figure f) { figures.add(f); }
    public void supprimerFigure(Figure f) { figures.remove(f); }
    public List<Figure> getFigures() { return figures; }

    public String afficherToutes() {
        if (figures.isEmpty()) return "(dessin vide)";
        StringBuilder sb = new StringBuilder("=== CONTENU DU DESSIN ===\n");
        for (Figure f : figures) {
            sb.append(f.dessiner()).append("\n");
        }
        return sb.toString();
    }

    public String traiter() {
        if (traiter == null) return "Aucune strategie de traitement definie";
        return traiter.traiter(this);
    }

    public void serialiser(String fichier) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))) {
            oos.writeObject(this);
        }
    }

    public static Dessin deserialiser(String fichier) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            return (Dessin) ois.readObject();
        }
    }
}
