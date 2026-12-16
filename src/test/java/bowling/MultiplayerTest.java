package bowling;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MultiplayerTest {
    private PartieMultijoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultijoueurs();
	}

	@Test
	void demarrageEtRotationEntreJoueurs() {
		String msg = partie.demarreNouvellePartie(new String[]{"Bastide", "Alice"});
		assertEquals("Prochain tir : joueur Bastide, tour n° 1, boule n° 1", msg);

		// Bastide fait 6 quilles -> doit relancer la boule 2 du tour 1
		msg = partie.enregistreLancer(6);
		assertEquals("Prochain tir : joueur Bastide, tour n° 1, boule n° 2", msg);

		// Bastide fait 4 quilles (spare) -> tour 1 fini, passe à Alice tour 1 boule 1
		msg = partie.enregistreLancer(4);
		assertEquals("Prochain tir : joueur Alice, tour n° 1, boule n° 1", msg);
	}

	@Test
	void lancerAvantDemarrageLeveException() {
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void joueurInconnuLeveException() {
		partie.demarreNouvellePartie(new String[]{"Bastide"});
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Inconnu"));
	}
    
}
