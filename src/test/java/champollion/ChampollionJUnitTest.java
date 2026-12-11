package champollion;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;

	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
	}

	// Raccourci pour créer une intervention
	private Intervention inter(UE ue, TypeIntervention type, int duree) {
		return new Intervention(LocalDate.of(2026, 12, 14), 8, duree, new Salle("A1", 30), ue, type);
	}

	@Test
	public void testNouvelEnseignant() {
		assertEquals(0, untel.heuresPrevues());
		assertTrue(untel.enSousService());
	}

	@Test
	public void testAjouteEnseignementEtHeures() {
		untel.ajouteEnseignement(uml, 10, 0, 0);   // 15 équiv. TD
		untel.ajouteEnseignement(uml, 0, 10, 4);   // 10 TD + 3 équiv. TD
		untel.ajouteEnseignement(java, 0, 0, 1);   // 0,75

		assertEquals(28, untel.heuresPrevuesPourUE(uml));   // 15 + 10 + 3
		assertEquals(1, untel.heuresPrevuesPourUE(java));   // 0,75 arrondi à 1
		assertEquals(0, untel.heuresPrevuesPourUE(new UE("Autre")));
		assertEquals(29, untel.heuresPrevues());            // 28 + 0,75 = 28,75 arrondi à 29
	}

	@Test
	public void testEnSousServiceFrontiere() {
		untel.ajouteEnseignement(uml, 0, 191, 0);
		assertTrue(untel.enSousService());
		untel.ajouteEnseignement(uml, 0, 1, 0);
		assertFalse(untel.enSousService());
	}

	@Test
	public void testResteAPlanifier() {
		assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));   // UE non enseignée

		untel.ajouteEnseignement(uml, 5, 10, 0);
		untel.ajouteEnseignement(java, 0, 10, 0);
		untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 4));

		assertEquals(6, untel.resteAPlanifier(uml, TypeIntervention.TD));   // décompté
		assertEquals(10, untel.resteAPlanifier(java, TypeIntervention.TD)); // autre UE ignorée
		assertEquals(5, untel.resteAPlanifier(uml, TypeIntervention.CM));   // autre type ignoré
	}

	@Test
	public void testAjouteInterventionAcceptee() {
		untel.ajouteEnseignement(uml, 0, 10, 0);
		untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 10));
		assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));
	}

	@Test
	public void testAjouteInterventionRefusee() {
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertThrows(IllegalArgumentException.class,
				() -> untel.ajouteIntervention(inter(java, TypeIntervention.TD, 2)));   // UE non enseignée
		assertThrows(IllegalArgumentException.class,
				() -> untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 11)));   // dépassement
		assertThrows(IllegalArgumentException.class,
				() -> untel.ajouteIntervention(inter(uml, TypeIntervention.CM, 2)));    // mauvais type
	}
}