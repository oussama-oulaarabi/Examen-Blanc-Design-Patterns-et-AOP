package com.enset.drawing.strategy;

import com.enset.drawing.model.Dessin;
import com.enset.drawing.model.Figure;

public class TraiterStandard implements ITraiter {
    @Override
    public String traiter(Dessin dessin) {
        StringBuilder sb = new StringBuilder("=== TRAITEMENT STANDARD ===\n");
        for (Figure f : dessin.getFigures()) {
            sb.append(f.dessiner()).append("\n");
        }
        sb.append("Total figures: ").append(dessin.getFigures().size());
        return sb.toString();
    }
}
