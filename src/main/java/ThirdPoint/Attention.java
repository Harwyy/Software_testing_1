package ThirdPoint;

import java.util.Map;

public class Attention {
    private final Observer observer;

    public Attention(Observer observer) {
        this.observer = observer;
    }

    public int calculateAttention(String creature, Map<String, Integer> actualRank) {
        int baseAttention = 10;
        if (observer == null) {
            throw new NullPointerException("Observer is null");
        }
        if (creature == null) {
            throw new NullPointerException("Creature is null");
        }
        if (actualRank == null) {
            return baseAttention;
        }
        Map<String, Integer> believedRanking = observer.getBelievedRanking();
        if (believedRanking == null || believedRanking.isEmpty()) {
            return baseAttention;
        }
        Integer place = believedRanking.get(creature);
        Integer actualPlace = actualRank.get(creature);
        if (place == null || actualPlace == null) {
            return baseAttention;
        }
        if (place.equals(actualPlace)) {
            return baseAttention + 90;
        } else {
            return baseAttention;
        }
    }

}