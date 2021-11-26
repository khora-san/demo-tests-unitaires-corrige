package fr.diginamic.enumerations;

/**
 * Représente une saison et fournit les 4 instances de saisons.
 * 
 * @author RichardBONNAMY
 *
 */
public enum Saison {

	/** Printemps */
	PRINTEMPS("Printemps", 1), 
	
	/** Eté */
	ETE("Eté", 2), 
	
	/** Automne */
	AUTOMNE("Automne", 3), 
	
	/** Hiver */
	HIVER("Hiver", 4);

	/** libelle */
	private String libelle;
	/** ordre */
	private int ordre;

	/**
	 * Constructeur
	 * 
	 * @param libelle libellé
	 * @param ordre   ordre
	 */
	private Saison(String libelle, int ordre) {
		this.libelle = libelle;
		this.ordre = ordre;
	}

	/**
	 * Permet de rechercher une Saison à partir de son libellé
	 * 
	 * @param libelle libellé
	 * @return {@link Saison}
	 */
	public static Saison getParLibelle(String libelle) {
		
		Saison[] saisons = Saison.values();
		for (Saison saison : saisons) {
			if (saison.getLibelle().equals(libelle)) {
				return saison;
			}
		}
		return null;
	}

	@Override
	public String toString() {
		return ordre + ". " + libelle;
	}

	/**
	 * Getter
	 * 
	 * @return the libelle
	 */
	public String getLibelle() {
		return libelle;
	}

	/**
	 * Getter
	 * 
	 * @return the ordre
	 */
	public int getOrdre() {
		return ordre;
	}
}
