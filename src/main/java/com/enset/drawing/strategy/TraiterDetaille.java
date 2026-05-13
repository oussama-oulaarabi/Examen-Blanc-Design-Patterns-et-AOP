package com.enset.drawing.strategy;

import com.enset.drawing.model.Dessin;
import com.enset.drawing.model.Figure;

public class TraiterDetaille implements ITraiter {
    @Override
    public String traiter(Dessin dessin) {
        StringBuilder sb = new StringBuilder("=== TRAITEMENT DETAILLE ===\n");
        double totalPerimetre = 0;
        double totalSurface = 0;

        for (Figure f : dessin.getFigures()) {
            sb.append(f.dessiner()).append("\n");
            totalPerimetre += f.perimetre();
            totalSurface += f.surface();
        }

        sb.append("\n--- Resume ---\n");
        sb.append("Figures: ").append(dessin.getFigures().size()).append("\n");
        sb.append("Perimetre total: ").append(String.format("%.2f", totalPerimetre)).append("\n");
        sb.append("Surface totale: ").append(String.format("%.2f", totalSurface));
        return sb.toString();
    }
}
