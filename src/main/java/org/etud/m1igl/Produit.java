package org.etud.m1igl;

import java.util.Objects;

/**
 * Classe Produit représentant un produit avec un prix et une référence
 */
public class Produit {
	/**
	 * Reference du produit
	 */
	private String reference;
	/**
	 * Prix unitaire du produit
	 */
	private double prix;
	/**
	 * TVA appliquee
	 */
	public static final double TVA = 0.20;

	/**
	 * Constructeur
	 * @param reference reference du produit
	 * @param prix prix du produit
	 */
	public Produit(final String reference, final double prix) {
		this.reference = reference;
		this.prix = prix;
	}

	/**
	 * @return prix
	 */
	public double getPrix() {
		return this.prix;
	}

	/**
	 * modifie le prix
	 */
	public void setPrix(final double prix) {
		this.prix = prix;
	}

	/**
	 * @return la reference si le prix est positif, null sinon
	 */
	public String getReference() {
		return this.prix > 0 ? reference : null;
	}
	/**
	 * Modifie la reference
	 * @param reference reference
	 */
	public void setReference(final String reference) {
		this.reference = reference;
	}

	@Override
	public int hashCode() {
		return Objects.hash(reference);
	}

	@Override
	public boolean equals(final Object produit) {
		if (this == produit) {
			return true;
		}
		if (produit == null) {
			return false;
		}
		if (getClass() != produit.getClass()) {
			return false;
		}
		return Objects.equals(reference, ((Produit) produit).reference);
	}
}
