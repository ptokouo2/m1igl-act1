package org.etud.m1igl;

import static org.etud.m1igl.TabAlgos.egaux;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Classe de tests de la methode {@link TabAlgos#egaux(int[], int[])}
 */
public class TabAlgosEgauxTest {

	/**
	 * TCE01: Vérifier l’égalité de deux tableaux null
	 */
	@Test
	public void testEgauxTableauxNulls() {
		final int[] tab1 = null;
		final int[] tab2 = null;
		assertTrue(egaux(tab1, tab2));
	}

	/**
	 * TCE02: Vérifier l’égalité de deux tableaux vides
	 */
	@Test
	public void testEgauxTableauxVides() {
		final int[] tab1 = {};
		final int[] tab2 = {};
		assertTrue(egaux(tab1, tab2));
	}
	/**
	 * TCE03: Vérifier l’égalité d’un tableau null et d’un tableau vide
	 */
	@Test
	public void testEgauxTableauxNullEtVide() {
		final int[] tab1 = null;
		final int[] tab2 = {};
		assertFalse(egaux(tab1, tab2));
	}

	/**
	 * TCE04: Vérifier l’égalité de deux tableaux de taille différente
	 */
	@Test
	public void testEgauxTableauxTaillesDifferentes() {
		final int[] tab1 = {1, 2, 3};
		final int[] tab2 = {1, 2};
		assertFalse(egaux(tab1, tab2));
	}

	/**
	 * TCE05: Vérifier l’égalité de deux tableaux de mêmes valeurs dans un ordre différent
	 */
	@Test
	public void testEgauxTableauxDifferentOrdre() {
		final int[] tab1 = {1, 2, 3};
		final int[] tab2 = {1, 3, 2};
		assertFalse(egaux(tab1, tab2));
	}

	/**
	 * TCE06: Vérifier l’égalité de deux tableaux de mêmes valeurs, dans le même ordre, avec répétitions
	 */
	@Test
	public void testEgauxTableauxEgauxAvecRepetitions() {
		final int[] tab1 = {1, 1, 2, 3};
		final int[] tab2 = {1, 1, 2, 3};
		assertTrue(egaux(tab1, tab2));
	}

	/**
	 * TCE07: Vérifier l’égalité de deux tableaux de même taille contenant uniquement 0
	 */
	@Test
	public void testEgauxTableauxNombreZero() {
		final int[] tab1 = {0, 0, 0};
		final int[] tab2 = {0, 0, 0};
		assertTrue(egaux(tab1, tab2));
	}
}
