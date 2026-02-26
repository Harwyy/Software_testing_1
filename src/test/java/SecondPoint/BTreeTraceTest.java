package SecondPoint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BTreeTraceTest {

    private BTree tree;

    @BeforeEach
    void setUp() {
        tree = new BTree();
    }

    @ParameterizedTest(name = "Вставка {0} -> трасса {1}")
    @MethodSource("insertTraceProvider")
    @DisplayName("Проверка трассировки вставки")
    void testInsertTrace(int[] keys, List<String> expectedTrace) {
        for (int key : keys) {
            tree.insert(key);
        }
        assertEquals(expectedTrace, tree.trace, "Накопленная трасса не совпадает с эталонной");
    }

    @ParameterizedTest(name = "Поиск {1} в дереве после вставки {0} -> трасса {2}")
    @MethodSource("findTraceProvider")
    @DisplayName("Проверка трассировки поиска")
    void testFindTrace(int[] keysToInsert, int searchKey, List<String> expectedTrace) {
        for (int key : keysToInsert) {
            tree.insert(key);
        }
        tree.trace.clear();
        tree.find(searchKey);
        assertEquals(expectedTrace, tree.trace, "Трасса поиска не совпадает с эталонной");
    }

    private static Stream<Arguments> findTraceProvider() {
        return Stream.of(
                Arguments.of(new int[]{}, 42, List.of("H", "K")),
                Arguments.of(new int[]{5}, 5, List.of("H", "I", "J")),
                Arguments.of(new int[]{5}, 10, List.of("H", "I", "K")),
                Arguments.of(new int[]{1,2,3,4,5}, 3, List.of("H", "I", "J")),
                Arguments.of(new int[]{1,2,3,4,5}, 4, List.of("H", "I", "L", "I", "J"))
        );
    }


    private static Stream<Arguments> insertTraceProvider() {
        return Stream.of(
                Arguments.of(new int[]{10}, List.of("A")),
                Arguments.of(new int[]{5, 3}, List.of("A", "A", "C")),
                Arguments.of(new int[]{1, 2, 3, 4}, List.of("A", "A", "C", "A", "C", "A", "C")),
                Arguments.of(new int[]{1, 2, 3, 4, 5}, List.of("A", "A", "C", "A", "C", "A", "C", "A", "C", "D", "E", "G")),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 6, 7, 8},
                        List.of("A", "A", "C", "A", "C", "A", "C", "A", "C", "D", "E", "G", "A", "B", "C", "A", "B", "C", "A", "B", "C", "D", "E", "F"))
        );
    }
}
