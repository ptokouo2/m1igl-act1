package org.etud.m1igl;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe principale
 */
public final class TabAlgos {
	private TabAlgos() {
	}

	/** @return valeur la plus grande d'un tableau. */
	public static int plusGrand(final int[] tab) {
		if(null == tab || tab.length < 1) {
			throw new IllegalArgumentException("Le tableau est vide ou null.");
		}
		int plusGrandElt = Integer.MIN_VALUE;
		for(final int valeur: tab) {
			if(plusGrandElt < valeur) {
				plusGrandElt = valeur;
			}
		}
		return plusGrandElt;
	}

	/**
	 * @return moyenne des valeurs du tableau.
	 * @throw IllegalArgumentException si tab et null ou vide.
	 **/
	public static double moyenne(final int[] tab) {
		if(null == tab || tab.length < 1) {
			throw new IllegalArgumentException("Le tableau est vide ou null.");
		}
		double totalElts = 0;
		for(final int valeur: tab) {
			totalElts += valeur;
		}
		return totalElts / tab.length;
	}

	/**
	 * Compare le contenu de 2 tableaux en tenant compte de l'ordre.
	 * 
	 * @return true si les 2 tableaux contiennent les mêmes éléments avec les mêmes
	 *         nombres d'occurences (avec les elements dans le meme ordre).
	 **/
	public static Boolean egaux(final int[] tab1, final int[] tab2) {
	    if(tab1 == null && tab2 == null) {
	        return true;
	    }
	    if (tab1 == null || tab2 == null || tab1.length != tab2.length) {
	        return false;
	    }
	    for(int i=0; i<tab1.length; i++) {
	    	if(tab1[i] != tab2[i]) {
	    		return false;
	    	}
	    }
	    return true;
	}

	/**
	 * Compare le contenu de 2 tableaux sans tenir compte de l'ordre.
	 * 
	 * @return true si les 2 tableaux contiennent les mêmes éléments avec les mêmes
	 *         nombres d'occurrence (pas forcément dans le meme ordre).
	 **/
	public static Boolean similaires(final int[] tab1, final int[] tab2) {
		if(tab1 == null && tab2 == null) {
	        return true;
	    }
	    if(tab1 == null || tab2 == null || tab1.length != tab2.length) {
	        return false;
	    }
	    final Map<Integer, Integer> nbreOccur = new HashMap<>();
	    for(final int valeur: tab1) {
	    	nbreOccur.put(valeur, nbreOccur.getOrDefault(valeur, 0) + 1);
	    }
	    for(final int valeur: tab2) {
	    	Integer compteur = nbreOccur.get(valeur);
	    	if(compteur == null) {
	    		return false;
	    	}
	    	if(compteur == 1) {
	    		nbreOccur.remove(valeur);
	    	}
	    	else {
	    		nbreOccur.put(valeur, compteur - 1);
	    	}
	    }
	    return nbreOccur.isEmpty(); 
	}
}