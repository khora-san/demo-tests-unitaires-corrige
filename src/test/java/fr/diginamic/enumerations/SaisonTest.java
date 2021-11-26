package fr.diginamic.enumerations;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.diginamic.enumerations.Saison;

class SaisonTest {

	@Test
	void testGetParLibelle() {
		Saison saison = Saison.getParLibelle("Hiver");
		assertEquals(Saison.HIVER, saison);
	}
	
	@Test
	void testGetParLibelleInexistant() {
		Saison saison = Saison.getParLibelle("Hiveree");
		assertNull(saison);
	}
	
	@Test
	void testGetParLibelleNull() {
		Saison saison = Saison.getParLibelle(null);
		assertNull(saison);
	}

}
