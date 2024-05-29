package fr.diginamic.immobilier.entites;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaisonTest {
	
	private static final double DELTA_CALCUL = 0.000001;
	
	Chambre ch1 = new Chambre(0, 12.5);
	Chambre ch2 = new Chambre(1, 10.4);
	Chambre ch3 = new Chambre(1, 11.1);
	WC wc1 = new WC(0, 2.0);
	WC wc2 = new WC(1, 1.9);
	Cuisine cuisine = new Cuisine(0, 15.6);
	Salon salon = new Salon(0, 45.5);
	SalleDeBain sdb1 = new SalleDeBain(0, 2.5);
	SalleDeBain sdb2 = new SalleDeBain(1, 5.2);
	Maison maisonComplete = null;
	
	@BeforeEach
	public void forEach() {
		maisonComplete = new Maison();
		maisonComplete.ajouterPiece(ch1);
		maisonComplete.ajouterPiece(ch2);
		maisonComplete.ajouterPiece(ch3);
		maisonComplete.ajouterPiece(cuisine);
		maisonComplete.ajouterPiece(sdb1);
		maisonComplete.ajouterPiece(sdb2);
		maisonComplete.ajouterPiece(salon);
		maisonComplete.ajouterPiece(wc1);
		maisonComplete.ajouterPiece(wc2);
	}

	@Test
	void testAjouterPiece() {
		Maison maison = new Maison();
		
		assertEquals(0, maison.getPieces().length);
		
		maison.ajouterPiece(ch1);
		assertEquals(1, maison.getPieces().length);
		
		maison.ajouterPiece(ch2);
		assertEquals(2, maison.getPieces().length);
	}
	
	@Test
	void testAjouterPieceNull() {
		Maison maison = new Maison();
		
		assertEquals(0, maison.getPieces().length);
		
		maison.ajouterPiece(null);
		assertEquals(0, maison.getPieces().length);
	}
	
	@Test
	void testAjouterPieceSuperficieNeg() {
		Maison maison = new Maison();
		
		assertEquals(0, maison.getPieces().length);
		
		maison.ajouterPiece(new Chambre(0, -1.2));
		assertEquals(0, maison.getPieces().length);
	}

	@Test
	void testNbPieces() {
		Maison maison = new Maison();
		
		assertEquals(0, maison.nbPieces());
		
		maison.ajouterPiece(ch1);
		assertEquals(1, maison.nbPieces());
		
		maison.ajouterPiece(ch2);
		assertEquals(2, maison.nbPieces());
		
		maison.ajouterPiece(null);
		assertEquals(2, maison.nbPieces());
	}

	@Test
	void testSuperficieEtage() {
		assertEquals(78.1, maisonComplete.superficieEtage(0), DELTA_CALCUL);
		assertEquals(28.6, maisonComplete.superficieEtage(1), DELTA_CALCUL);
	}

	@Test
	void testSuperficieTypePiece() {
		assertEquals(34.0, maisonComplete.superficieTypePiece(Piece.TYPE_CHAMBRE), DELTA_CALCUL);
		assertEquals(3.9, maisonComplete.superficieTypePiece(Piece.TYPE_WC), DELTA_CALCUL);
		assertEquals(0.0, maisonComplete.superficieTypePiece("Pouet"), DELTA_CALCUL);
	}

	@Test
	void testCalculerSurface() {
		assertEquals(106.7, maisonComplete.calculerSurface(), DELTA_CALCUL);
	}

}
