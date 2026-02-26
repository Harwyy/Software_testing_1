package ThirdPoint;

import java.util.*;

public class IntelligenceRanking {

    public Map<String, Integer> computeRanking(List<Creature> beings) {
        if (beings == null || beings.isEmpty()) {
            return Collections.emptyMap();
        }

        List<Creature> sorted = beings.stream()
                .sorted(Comparator.comparingInt(Creature::getIntelligenceLevel).reversed())
                .toList();

        Map<String, Integer> ranking = new LinkedHashMap<>();
        int place = 1;
        for (int i = 0; i < sorted.size(); i++) {
            Creature current = sorted.get(i);
            if (i > 0 && current.getIntelligenceLevel() < sorted.get(i - 1).getIntelligenceLevel()) {
                place++;
            }
            ranking.put(current.getSpecies(), place);
        }
        return ranking;
    }
}