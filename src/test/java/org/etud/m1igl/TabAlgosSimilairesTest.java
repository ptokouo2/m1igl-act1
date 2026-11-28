package org.etud.m1igl;

import static org.etud.m1igl.TabAlgos.similaires;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Classe de tests de la methode {@link TabAlgos#similaires(int[], int[])}
 */
public class TabAlgosSimilairesTest {

	/**
	 * TCS01: Vérifier la similitude de deux tableaux null
	 */
	@Test
	public void testSimilairesTableauxNulls() {
		final int[] tab1 = null;
		final int[] tab2 = null;
		assertTrue(similaires(tab1, tab2));
	}

	/**
	 * TCS02: Vérifier la similitude de deux tableaux vides
	 */
	@Test
	public void testSimilairesTableauxVides() {
		final int[] tab1 = {};
		final int[] tab2 = {};
		assertTrue(similaires(tab1, tab2));
	}
	/**
	 * TCS03: Vérifier la similitude d’un tableau null et d’un tableau vide
	 */
	@Test
	public void testSimilairesTableauxNullEtVide() {
		final int[] tab1 = null;
		final int[] tab2 = {};
		assertFalse(similaires(tab1, tab2));
	}

	/**
	 * TCS04: Vérifier la similitude de deux tableaux de taille différente
	 */
	@Test
	public void testSimilairesTableauxTaillesDifferentes() {
		final int[] tab1 = {1, 2, 3};
		final int[] tab2 = {1, 2};
		assertFalse(similaires(tab1, tab2));
	}

	/**
	 * TCS05: Vérifier la similitude de deux tableaux de mêmes valeurs dans un ordre différent
	 */
	@Test
	public void testSimilairesTableauxDifferentOrdre() {
		final int[] tab1 = {1, 2, 3};
		final int[] tab2 = {1, 3, 2};
		assertTrue(similaires(tab1, tab2));
	}

	/**
	 * TCS06: Vérifier la similitude de deux tableaux de mêmes valeurs, dans le même ordre, avec répétitions
	 */
	@Test
	public void testSimilairesTableauxSimilairesAvecRepetitions() {
		final int[] tab1 = {1, 1, 2, 3};
		final int[] tab2 = {1, 1, 2, 3};
		assertTrue(similaires(tab1, tab2));
	}

	/**
	 * TCS07: Vérifier la similitude de deux tableaux de même taille contenant uniquement 0
	 */
	@Test
	public void testSimilairesTableauxNombreZero() {
		final int[] tab1 = {0, 0, 0};
		final int[] tab2 = {0, 0, 0};
		assertTrue(similaires(tab1, tab2));
	}
}
