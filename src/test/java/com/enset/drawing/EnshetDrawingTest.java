package com.enset.drawing;

import com.enset.drawing.model.*;
import com.enset.drawing.strategy.ITraiter;
import com.enset.drawing.strategy.TraiterDetaille;
import com.enset.drawing.strategy.TraiterStandard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.*;
import static org.junit.jupiter.api.Assertions.*;

class EnshetDrawingTest {

    private Dessin dessin;

    @BeforeEach
    void setUp() {
        dessin = new Dessin();
    }

    @Test
    void testPerimetreCercle() {
        Cercle c = new Cercle(new Point(0, 0), 5);
        assertEquals(2 * Math.PI * 5, c.perimetre(), 0.001);
    }

    @Test
    void testSurfaceCercle() {
        Cercle c = new Cercle(new Point(0, 0), 5);
        assertEquals(Math.PI * 25, c.surface(), 0.001);
    }

    @Test
    void testPerimetreRectangle() {
        Rectangle r = new Rectangle(new Point(0, 0), 4, 3);
        assertEquals(14, r.perimetre(), 0.001);
    }

    @Test
    void testSurfaceRectangle() {
        Rectangle r = new Rectangle(new Point(0, 0), 4, 3);
        assertEquals(12, r.surface(), 0.001);
    }

    @Test
    void testAjoutEtAffichage() {
        dessin.ajouterFigure(new Cercle(new Point(0, 0), 5));
        dessin.ajouterFigure(new Rectangle(new Point(1, 1), 4, 3));
        assertEquals(2, dessin.getFigures().size());
    }

    @Test
    void testCompositeGroupe() {
        Groupe groupe = new Groupe("Test");
        groupe.ajouter(new Cercle(new Point(0, 0), 1));
        groupe.ajouter(new Rectangle(new Point(0, 0), 2, 2));
        dessin.ajouterFigure(groupe);
        assertEquals(1, dessin.getFigures().size());
        assertEquals(2 * Math.PI * 1 + 2 * (2 + 2), groupe.perimetre(), 0.001);
        assertEquals(Math.PI * 1 + 4, groupe.surface(), 0.001);
    }

    @Test
    void testCompositeAvecSousGroupe() {
        Groupe groupe = new Groupe("Parent");
        Groupe sousGroupe = new Groupe("Enfant");
        sousGroupe.ajouter(new Cercle(new Point(0, 0), 2));
        groupe.ajouter(sousGroupe);
        groupe.ajouter(new Rectangle(new Point(0, 0), 3, 3));
        assertEquals(2 * Math.PI * 2 + 2 * (3 + 3), groupe.perimetre(), 0.001);
    }

    @Test
    void testObserver() {
        Cercle c = new Cercle(new Point(0, 0), 5);
        Rectangle r = new Rectangle(new Point(1, 1), 4, 3);
        int oldEpaisseur = 1;
        assertEquals(oldEpaisseur, c.getInfos().contains("epaisseur=1") ? 1 : 0);

        Parametrage.getInstance().setEpaisseurContour(5);
        assertTrue(c.getInfos().contains("epaisseur=5"));
        assertTrue(r.getInfos().contains("epaisseur=5"));
        Parametrage.getInstance().setEpaisseurContour(1);
    }

    @Test
    void testStrategieStandard() {
        dessin.ajouterFigure(new Cercle(new Point(0, 0), 5));
        dessin.setTraiter(new TraiterStandard());
        String result = dessin.traiter();
        assertTrue(result.contains("TRAITEMENT STANDARD"));
        assertTrue(result.contains("CERCLE"));
    }

    @Test
    void testStrategieDetaillee() {
        dessin.ajouterFigure(new Cercle(new Point(0, 0), 5));
        dessin.ajouterFigure(new Rectangle(new Point(1, 1), 4, 3));
        dessin.setTraiter(new TraiterDetaille());
        String result = dessin.traiter();
        assertTrue(result.contains("TRAITEMENT DETAILLE"));
        assertTrue(result.contains("Perimetre total"));
        assertTrue(result.contains("Surface totale"));
    }

    @Test
    void testChangementStrategieDynamique() {
        dessin.ajouterFigure(new Cercle(new Point(0, 0), 5));
        dessin.setTraiter(new TraiterStandard());
        String r1 = dessin.traiter();
        assertTrue(r1.contains("STANDARD"));
        dessin.setTraiter(new TraiterDetaille());
        String r2 = dessin.traiter();
        assertTrue(r2.contains("DETAILLE"));
    }

    @Test
    void testSerialisation() throws Exception {
        dessin.ajouterFigure(new Cercle(new Point(0, 0), 5));
        dessin.ajouterFigure(new Rectangle(new Point(1, 1), 4, 3));
        String fichier = "test_dessin.ser";
        dessin.serialiser(fichier);
        Dessin charge = Dessin.deserialiser(fichier);
        assertEquals(2, charge.getFigures().size());
        assertTrue(charge.getFigures().get(0) instanceof Cercle);
        assertTrue(charge.getFigures().get(1) instanceof Rectangle);
        new File(fichier).delete();
    }

    @Test
    void testSingletonParametrage() {
        Parametrage p1 = Parametrage.getInstance();
        Parametrage p2 = Parametrage.getInstance();
        assertSame(p1, p2);
    }

    @Test
    void testSuppressionFigure() {
        Cercle c = new Cercle(new Point(0, 0), 5);
        Rectangle r = new Rectangle(new Point(1, 1), 4, 3);
        dessin.ajouterFigure(c);
        dessin.ajouterFigure(r);
        assertEquals(2, dessin.getFigures().size());
        dessin.supprimerFigure(c);
        assertEquals(1, dessin.getFigures().size());
    }
}
