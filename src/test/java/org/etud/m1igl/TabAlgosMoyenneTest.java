package org.etud.m1igl;

import static org.etud.m1igl.TabAlgos.moyenne;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Classe de tests de la methode {@link TabAlgos#moyenne(int[])}
 */
public class TabAlgosMoyenneTest {

	/**
	 * TCM01: Vérifier la moyenne dans un tableau de nombres positifs
	 */
	@Test
	public void testMoyenneTableauNombresPositifs() {
		final int[] tab = {3, 2, 4, 1};
		assertTrue(2.5 == moyenne(tab));
	}

	/**
	 * TCM02: Vérifier la moyenne dans un tableau de nombres négatifs
	 */
	@Test
	public void testMoyenneTableauNombresNegatifs() {
		final int[] tab = {-3,- 2, -4, -1};
		assertTrue(-2.5 == moyenne(tab));
	}

	/**
	 * TCM03: Vérifier la moyenne dans un tableau de nombres positifs, negatifs et nuls
	 */
	@Test
	public void testMoyenneTableauNombresMixtes() {
		final int[] tab = {3,- 2, 0, -1};
		assertTrue(0 == moyenne(tab));
	}

	/**
	 * TCM04: Vérifier la moyenne dans un tableau de nombres avec répétitions
	 */
	@Test
	public void testMoyenneTableauNombresAvecRepetitions() {
		final int[] tab = {3,- 2, 0, 3};
		assertTrue(1 == moyenne(tab));
	}

	/**
	 * TCM05: Vérifier la moyenne dans un tableau d’un nombre
	 */
	@Test
	public void testMoyenneTableauUnNombre() {
		final int[] tab = {1};
		assertTrue(1 == moyenne(tab));
	}

	/**
	 * TCM06: Vérifier la moyenne dans un tableau vide
	 */
	@Test
	public void testMoyenneTableauVide() {
		final int[] tab = {};
		assertThrows(IllegalArgumentException.class, () -> moyenne(tab));
	}

	/**
	 * TCM07: Vérifier la moyenne dans un tableau null
	 */
	@Test
	public void testMoyenneTableauNull() {
		assertThrows(IllegalArgumentException.class, () -> moyenne(null));
	}
}
