package EtatPassager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EtatPassagerTest {

    EtatPassager teo;
    EtatPassager mateo;
    EtatPassager matieu;

    @BeforeEach
    void setUp() {
         teo = new EtatPassager(EtatPassager.Etat.DEHORS);
         mateo = new EtatPassager(EtatPassager.Etat.ASSIS);
         matieu = new EtatPassager(EtatPassager.Etat.DEBOUT);
    }

    @AfterEach
    void tearDown() {
        Object teo = null;
        Object mateo = null;
        Object matieu = null;
    }

    @Test
    @DisplayName("Verification de l' initialisation des instances teo, mateo matieu")
    void TestObject(){
        assertNotNull(teo, " instance teo creer en debut de test");
        assertNotNull(mateo," passager mateo creer en debut de test");
        assertNotNull(matieu," passager matieu creer en debut de test");
    }

    @Test
    @DisplayName("Test sur l'etat extérieur d' un passager")
    void estExterieur() {

        assertAll(
                () -> assertTrue(teo.estExterieur(),"teo est dehors"),
                () -> assertFalse(mateo.estExterieur()," mateo est assi pas à l'exterieur "),
                () -> assertFalse(matieu.estExterieur(), "matieu est debout pas dehors")
        );
    }

    @Test
    @DisplayName(" Test sur l'état assis d'un passager")
    void estAssis() {

        assertAll(
                () -> assertTrue(mateo.estAssis(), "mateo est Assis"),
                () -> assertFalse(teo.estAssis(), "teo est dehors pas assis"),
                () -> assertFalse(matieu.estAssis(),"matieu est debout pas assis")
        );
    }

    @Test
    @DisplayName(" Test sur l'état debout d'un pasager")
    void estDebout() {

        assertAll(
                () -> assertTrue(matieu.estDebout(), "matieu est debout"),
                () -> assertFalse(teo.estDebout(),"teo est dehors pas debout"),
                () -> assertFalse(mateo.estDebout(),"mateo est assis pas debout")
        );
    }

    @Test
    @DisplayName(" Test sur l'état d'un passager à bord ")
    void estInterieur() {
        assertAll(
                () -> assertTrue(mateo.estInterieur(),"mateo est à l'interrieur"),
                () -> assertTrue(matieu.estInterieur(),"matieu est à l'interrieur"),
                () -> assertFalse(teo.estInterieur(), "teo est dehors pas dedans")
        );
    }
}