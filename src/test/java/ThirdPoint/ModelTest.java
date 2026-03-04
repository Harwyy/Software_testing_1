package ThirdPoint;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ModelTest {

    @Test
    @Order(1)
    void testHumanCreation(){
        Human human = new Human(1, 75);
        assertEquals(1, human.getId());
        assertEquals(75, human.getIntelligenceLevel());
        assertEquals("Human", human.getSpecies());
    }

    @Test
    @Order(2)
    void testOtherCreatureCreation(){
        OtherCreature crow = new OtherCreature(2, "Crow", 100);
        assertEquals(2, crow.getId());
        assertEquals(100, crow.getIntelligenceLevel());
        assertEquals("Crow", crow.getSpecies());
    }

    @Test
    @Order(3)
    void testRankingComputation(){
        List<Creature> creatures = new ArrayList<>();;
        creatures.add(new Human(1, 150));
        creatures.add(new OtherCreature(2, "Crow", 100));
        creatures.add(new OtherCreature(3, "Dolphin", 150));
        creatures.add(new OtherCreature(4, "Monkey", 10));

        IntelligenceRanking ranking = new IntelligenceRanking();
        Map<String, Integer> result = ranking.computeRanking(creatures);

        assertEquals(1, result.get("Human"));
        assertEquals(2, result.get("Crow"));
        assertEquals(1, result.get("Dolphin"));
        assertEquals(3, result.get("Monkey"));
    }

    @Test
    @Order(4)
    void testObserverBelief(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Human", 2, "Crow", 3);

        Observer firstObserver = new Observer(1, "Independent observer 1");
        firstObserver.setBelievedRanking(Map.of("Human", 1, "Dolphin", 2));

        Observer secondObserver = new Observer(2, "Independent observer 2");
        secondObserver.setBelievedRanking(Map.of("Dolphin", 1, "Human", 2));

        Observer blindObserver = new Observer(3, "Blind observer");
        blindObserver.setBelievedRanking(null);

        Observer imaginativeObserver = new Observer(4, "Imaginative observer");
        imaginativeObserver.setBelievedRanking(Map.of("Dolphin", 1, "Human", 2, "Crow", 3, "Monkey", 4));

        assertFalse(firstObserver.isBeliefCorrect(actualRank));
        assertTrue(secondObserver.isBeliefCorrect(actualRank));
        assertTrue(blindObserver.isBeliefCorrect(actualRank));
        assertTrue(imaginativeObserver.isBeliefCorrect(actualRank));
    }

    @Test
    @Order(5)
    @DisplayName("Совпадение мнения и факта → внимание = 100")
    void testMatchObserverAttention(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Human", 3, "Crow", 2);

        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 3, "Dolphin", 1));

        Attention attention = new Attention(observer);

        assertEquals(100, attention.calculateAttention("Human", actualRank));
    }

    @Test
    @Order(6)
    @DisplayName("Несовпадение мнения и факта → внимание = 10")
    void testMismatchObserverAttention(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Human", 2, "Crow", 3);

        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 1, "Dolphin", 2));

        Attention attention = new Attention(observer);

        assertEquals(10, attention.calculateAttention("Human", actualRank));
    }

    @Test
    @Order(7)
    @DisplayName("Отсутствие существа в фактическом рейтинге → внимание = 10")
    void testCreatureNotInActual(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Crow", 2);

        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 1, "Dolphin", 2));

        Attention attention = new Attention(observer);

        assertEquals(10, attention.calculateAttention("Human", actualRank));
    }

    @Test
    @Order(8)
    @DisplayName("Отсутствие мнения → внимание = 10")
    void testNullBelievedRanking(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Crow", 2, "Human", 3);

        Observer firstObserver = new Observer(1, "Independent observer 1");
        firstObserver.setBelievedRanking(Map.of());
        Attention firstAttention = new Attention(firstObserver);
        assertEquals(10, firstAttention.calculateAttention("Human", actualRank));

        Observer secondObserver = new Observer(2, "Independent observer 2");
        secondObserver.setBelievedRanking(null);
        Attention secondAttention = new Attention(secondObserver);
        assertEquals(10, secondAttention.calculateAttention("Human", actualRank));
    }

    @Test
    @Order(9)
    @DisplayName("Отсутствие наблюдателя → исключение")
    void testNullObserver(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Crow", 2, "Human", 3);

        Attention attention = new Attention(null);
        assertThrows(NullPointerException.class, () -> attention.calculateAttention("Human", actualRank));
    }

    @Test
    @Order(10)
    @DisplayName("Отсутствие фактического рейтинга → исключение")
    void testNullActualRank() {
        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 2));
        Attention attention = new Attention(observer);
        assertEquals(10, attention.calculateAttention("Human", null));
    }

    @Test
    @Order(11)
    @DisplayName("Отсутствие вида существа → исключение")
    void testNullCreature() {
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Crow", 2, "Human", 3);
        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 2));
        Attention attention = new Attention(observer);
        assertThrows(NullPointerException.class, () -> attention.calculateAttention(null, actualRank));
    }

    @Test
    @Order(12)
    @DisplayName("Наблюдатель считает коррекно о существе")
    void testBeliefDefineCreatureCorrect(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Crow", 3, "Human", 2);
        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 2));
        assertTrue(observer.isBeliefDefineCreature(actualRank, "Human"));
    }

    @Test
    @Order(13)
    @DisplayName("Наблюдатель считает некоррекно о существе")
    void testBeliefDefineCreatureIncorrect(){
        Map<String, Integer> actualRank = Map.of("Dolphin", 1, "Crow", 2, "Human", 3);
        Observer observer = new Observer(1, "Independent observer");
        observer.setBelievedRanking(Map.of("Human", 2));
        assertFalse(observer.isBeliefDefineCreature(actualRank, "Human"));
        assertFalse(observer.isBeliefDefineCreature(actualRank, "Unknown"));
        assertFalse(observer.isBeliefDefineCreature(actualRank, null));
        assertFalse(observer.isBeliefDefineCreature(actualRank, ""));
    }
}
