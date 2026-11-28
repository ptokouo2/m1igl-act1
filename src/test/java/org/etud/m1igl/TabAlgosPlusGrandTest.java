package org.etud.m1igl;

import static org.etud.m1igl.TabAlgos.plusGrand;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Classe de tests de la methode {@link TabAlgos#plusGrand(int[])}
 */
public class TabAlgosPlusGrandTest {

	/**
	 * TCG01: Vérifier la recherche du plus grand nombre dans un tableau de nombres positifs
	 */
	@Test
	public void testPlusGrandTableauNombresPositifs() {
		final int[] tab = {3, 2, 4, 1};
		assertTrue(4 == plusGrand(tab));
	}

	/**
	 * TCG02: Vérifier la recherche du plus grand nombre dans un tableau de nombres négatifs
	 */
	@Test
	public void testPlusGrandTableauNombresNegatifs() {
		final int[] tab = {-3,- 2, -4, -1};
		assertTrue(-1 == plusGrand(tab));
	}

	/**
	 * TCG03: Vérifier la recherche du plus grand nombre dans un tableau de nombres positifs, negatifs et nuls
	 */
	@Test
	public void testPlusGrandTableauNombresMixtes() {
		final int[] tab = {3,- 2, 0, -1};
		assertTrue(3 == plusGrand(tab));
	}

	/**
	 * TCG04: Vérifier la recherche du plus grand nombre dans un tableau de nombres avec répétitions
	 */
	@Test
	public void testPlusGrandTableauNombresAvecRepetitions() {
		final int[] tab = {3,- 2, 0, 3};
		assertTrue(3 == plusGrand(tab));
	}

	/**
	 * TCG05: Vérifier la recherche du plus grand nombre dans un tableau d’un nombre
	 */
	@Test
	public void testPlusGrandTableauUnNombre() {
		final int[] tab = {1};
		assertTrue(1 == plusGrand(tab));
	}

	/**
	 * TCG06: Vérifier la recherche du plus grand nombre dans un tableau vide
	 */
	@Test
	public void testPlusGrandTableauVide() {
		final int[] tab = {};
		assertThrows(IllegalArgumentException.class, () -> plusGrand(tab));
	}

	/**
	 * TCG07: Vérifier la recherche du plus grand nombre dans un tableau null
	 */
	@Test
	public void testPlusGrandTableauNull() {
		assertThrows(IllegalArgumentException.class, () -> plusGrand(null));
	}
}
