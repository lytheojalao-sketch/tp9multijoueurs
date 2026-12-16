package bowling;

public class PartieMultijoueurs implements IPartieMultiJoueurs {
    private String[] nomsJoueurs;
	private PartieMonoJoueur[] partiesJoueurs;
	private int indexJoueurCourant;
	private int nombreJoueurs;
	private boolean partieDemarree;
	private boolean partieTerminee;
    public PartieMultijoueurs() {
		this.partieDemarree = false;
		this.partieTerminee = false;
		this.nombreJoueurs = 0;
	}
    @Override
    public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
        this.nombreJoueurs = nomsDesJoueurs.length;
		this.nomsJoueurs = new String[nombreJoueurs];
		this.partiesJoueurs = new PartieMonoJoueur[nombreJoueurs];

		for (int i = 0; i < nombreJoueurs; i++) {
			String nom = nomsDesJoueurs[i];
			this.nomsJoueurs[i] = nom;
			this.partiesJoueurs[i] = new PartieMonoJoueur();
		}

		this.indexJoueurCourant = 0;
		this.partieDemarree = true;
		this.partieTerminee = false;

		return messageProchainTir();
	}

   @Override
	public String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException {
		if (!partieDemarree) {
			throw new IllegalStateException("La partie n'est pas démarrée.");
		}
		if (partieTerminee) {
			return "Partie terminée";
		}

		PartieMonoJoueur partieActuelle = partiesJoueurs[indexJoueurCourant];
		boolean doitRelancer = partieActuelle.enregistreLancer(nombreDeQuillesAbattues);

		if (!doitRelancer) {
			if (tousLesJoueursOntFini()) {
				partieTerminee = true;
				return "Partie terminée";
			}
			indexJoueurCourant++;
			if (indexJoueurCourant >= nombreJoueurs) {
				indexJoueurCourant = 0;
			}
		}

		return messageProchainTir();
	}

	@Override
	public int scorePour(String nomDuJoueur) throws IllegalArgumentException {
		if (nomDuJoueur != null && partiesJoueurs != null) {
			for (int i = 0; i < nombreJoueurs; i++) {
				if (nomDuJoueur.equals(nomsJoueurs[i])) {
					return partiesJoueurs[i].score();
				}
			}
		}
		throw new IllegalArgumentException("Le joueur '" + nomDuJoueur + "' ne joue pas dans cette partie.");
	}

	private boolean tousLesJoueursOntFini() {
		for (int i = 0; i < nombreJoueurs; i++) {
			if (!partiesJoueurs[i].estTerminee()) {
				return false;
			}
		}
		return true;
	}

	private String messageProchainTir() {
		String nom = nomsJoueurs[indexJoueurCourant];
		PartieMonoJoueur partieActuelle = partiesJoueurs[indexJoueurCourant];
		int tour = partieActuelle.numeroTourCourant();
		int boule = partieActuelle.numeroProchainLancer();
		return "Prochain tir : joueur " + nom + ", tour n° " + tour + ", boule n° " + boule;
	}

}
