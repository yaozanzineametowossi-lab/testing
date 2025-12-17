package JaugeNaturel;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.SQLOutput;

import static org.junit.jupiter.api.Assertions.*;

// Créattion de la classe test jaugeNaturelTest

class jaugeNaturelTest {

     /*
        préparation de l'environnement de test avec SetUp()
        Elle permet d'initialiser les ressources avant chaque test
        Elle appeler avant le début de chaque test
     */

    @BeforeEach
    void setUp() throws Exception {
       jaugeNaturel jauge = new  jaugeNaturel(0,50, 50);
    }
/*
    Netoyage des ressources après chaque utilisation par la méthode tearDown()
    Elle permet de netoyer les ressources après chaque test
    Elle est appelé après chaque test
*/
    @AfterEach
    void tearDown() {
        Object jauge = null;
    }

    @Test
    @DisplayName("Test de quelque assertion sur la méthode est rouge")
     void TestestRouge() {
        jaugeNaturel jauge =  new jaugeNaturel(0,50, 50);
        assertTrue( jauge.estRouge()," Ma jauge est rouge");

        jaugeNaturel jauge1 = new jaugeNaturel(0,50, 25);
        assertFalse( jauge1.estRouge(), " Ma jauge n'est pas rouge");

        jaugeNaturel jauge2 = new jaugeNaturel(0, 50, 0);
        assertFalse( jauge2.estRouge(), "Ma jauge n'est pas rouge");
    }

    @Test
    @DisplayName("Quelques assertion sur estVert()")
    void TestestVert() {

        jaugeNaturel jauge = new jaugeNaturel(0,50, 50);
        jaugeNaturel jauge1 = new jaugeNaturel(0,50, 25);
        jaugeNaturel jauge2 = new jaugeNaturel(0,50, 0);
        assertAll(
                () -> assertTrue(jauge1.estVert(), "jauge1 est vert"),
                () -> assertFalse(jauge.estVert(), "jauge n'est pas vert"),
                () -> assertFalse(jauge2.estVert(), "jauge2 n'est pas vert")
        );
    }

    @Test
    void estBleu() {

        jaugeNaturel jauge = new jaugeNaturel(0,50, 50);
        jaugeNaturel jauge1 = new jaugeNaturel(0,50, 25);
        jaugeNaturel jauge2 = new jaugeNaturel(0,50,0);

        assertAll(
                () -> assertTrue(jauge2.estBleu(), "jauge2 est bleue"),
                () -> assertFalse(jauge1.estBleu(), " jauge1 nest pas Bleu"),
                () -> assertFalse(jauge.estBleu(),"jauge n'est pas Bleu")
        );
    }

    @Test
    @DisplayName("Test de la méthode incrementer() sur l'instance jauge")
    void incrementer() {

        jaugeNaturel jauge = new jaugeNaturel(0,50, 49);

        assertTrue(jauge.estVert(), "jauge est vert");

        jauge.incrementer();

        assertFalse(jauge.estVert(), "jauge n'est plus vert");
        assertTrue(jauge.estRouge(),"jauge est maintenant rouge");

    }

    @Test
    @DisplayName("Test de la méthode .decrementer() sur l'instance jauge")
    void decrementer() {

        jaugeNaturel jauge = new jaugeNaturel(0, 50, 51);

        assertTrue(jauge.estRouge(), " jauge est rouge");

        jauge.decrementer();
        jauge.decrementer();
        jauge.decrementer();

        assertTrue(jauge.estVert()," jauge est maintenant vert");
        assertFalse(jauge.estRouge(), "jauge n'est plus rouge");
    }

    @Test
    @DisplayName("Test cas limite vieMax < vigieMin")
    void TestLimiteCas1() {

    // On initialise un objet de notre cas

        jaugeNaturel jauge = new jaugeNaturel(10, 1, 10);

    // On observe son état

        System.out.println(" Etat de la jauge "+jauge.toString());
        System.out.println(" -> est Rouge " +jauge.estRouge());
        System.out.println(" -> est Vert " +jauge.estVert());
        System.out.println(" -> est Bleu " +jauge.estBleu());

        // Le test provoque deux assetion vraie
    }


    @Test
    @DisplayName("Test du cas limite vigieMin = VigieMax")
    void TestLimiteCas2() {
        jaugeNaturel jauge = new jaugeNaturel(10,10,10);

        System.out.println(" Etat de la jauge "+jauge.toString());
        System.out.println(" -> est Rouge " +jauge.estRouge());
        System.out.println(" -> est Vert " +jauge.estVert());
        System.out.println(" -> est Bleu " +jauge.estBleu());

        // Deux assertions également vrai dans le retour
    }
}