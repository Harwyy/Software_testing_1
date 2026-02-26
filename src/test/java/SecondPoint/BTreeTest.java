package SecondPoint;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BTreeTest {

    private BTree tree;

    @BeforeEach
    void setUp() {
        tree = new BTree();
    }

    @Test
    @DisplayName("Пустое дерево: поиск отсутствующего ключа")
    @Order(1)
    void testFindInEmptyTree() {
        assertFalse(tree.find(42));
    }

    @ParameterizedTest(name = "Максимальное количество ключей в ноде для {0} не превышает 4")
    @MethodSource("keyArraysProvider")
    @DisplayName("Проверка максимального количество ключей в ноде")
    @Order(2)
    void testMaxKeysSize(int[] keys){
        for (int key : keys) {
            tree.insert(key);
        }
        int maxSize = getMaxKeySize(tree.root);
        assertTrue(maxSize <= 4, "Максимальный размер ключей = " + maxSize);
    }


    @ParameterizedTest(name = "Все листья на одной глубине для {0}")
    @MethodSource("keyArraysProvider")
    @DisplayName("Проверка сбалансированности (глубина листьев)")
    @Order(3)
    void testAllLeavesSameDepth(int[] keys) {
        for (int key : keys) {
            tree.insert(key);
        }
        int leafDepth = checkLeafDepth(tree.root, 0, -1);
        assertTrue(leafDepth >= 0, "Дерево не должно быть пустым");
    }

    @ParameterizedTest(name = "Вставка {0} и проверка наличия всех ключей")
    @MethodSource("keyArraysProvider")
    @DisplayName("Проверка поиска элемента в дереве")
    @Order(4)
    void testFindAllKeys(int[] keys) {
        for (int key : keys) {
            tree.insert(key);
        }
        for (int key : keys) {
            assertTrue(tree.find(key), "Ключ " + key + " должен быть найден");
        }
        assertFalse(tree.find(-1), "Ключ -1 не должен быть найден");
    }

    @ParameterizedTest(name = "Вставка больших наборов")
    @MethodSource("largeKeyArraysProvider")
    @DisplayName("Проверка вставки множества ключей")
    @Order(5)
    void testLargeInsertion(int[] keys) {
        for (int key : keys) {
            tree.insert(key);
        }
        for (int key : keys) {
            assertTrue(tree.find(key), "Ключ " + key + " не найден");
        }
    }

    private int checkLeafDepth(BTree.Node node, int depth, int knownDepth) {
        if (node == null) return knownDepth;
        if (node.leaf) {
            if (knownDepth == -1) {
                return depth;
            } else {
                assertEquals(knownDepth, depth, "Листья должны быть на одной глубине");
                return knownDepth;
            }
        } else {
            for (BTree.Node child : node.children) {
                knownDepth = checkLeafDepth(child, depth + 1, knownDepth);
            }
            return knownDepth;
        }
    }

    private int getMaxKeySize(BTree.Node root){
        if (root.leaf){
            return root.keys.size();
        }
        int max = 0;
        for (BTree.Node child : root.children){
            max = Math.max(max, getMaxKeySize(child));
        }
        return max;
    }

    private static Stream<Arguments> keyArraysProvider() {
        return Stream.of(
                Arguments.of((Object) new int[]{10, 20, 5, 6}),
                Arguments.of((Object) new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}),
                Arguments.of((Object) new int[]{50, 40, 30, 20, 10, 5, 15, 25, 35, 45}),
                Arguments.of((Object) new int[]{100, 90, 80, 70, 60, 50, 40, 30, 20, 10, 0}),
                Arguments.of((Object) new int[]{5, 5, 5, 5, 5})
        );
    }

    private static Stream<Arguments> largeKeyArraysProvider() {
        int[] arr1 = new int[500];
        for (int i = 0; i < 500; i++) arr1[i] = i;
        int[] arr2 = new int[1000];
        for (int i = 0; i < 1000; i++) arr2[i] = i * 2;
        return Stream.of(
                Arguments.of((Object) arr1),
                Arguments.of((Object) arr2)
        );
    }
}
