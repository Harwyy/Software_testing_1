package ThirdPoint;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Observer {
    private final int id;
    private final String name;
    private Map<String, Integer> believedRanking;

    public Observer(int id, String name) {
        this.id = id;
        this.name = name;
    }


    public boolean isBeliefCorrect(Map<String, Integer> actualRanking) {
        if (actualRanking == null) return false;
        if (believedRanking == null) return false;

        for (Map.Entry<String, Integer> entry : believedRanking.entrySet()) {
            if (!actualRanking.containsKey(entry.getKey())) {
                continue;
            }
            if (!Objects.equals(entry.getValue(), actualRanking.get(entry.getKey()))) {
                return false;
            }
        }

        return true;
    }

    public boolean isBeliefDefineCreature(Map<String, Integer> actualRanking, String creature){
        if (believedRanking == null || actualRanking == null || creature == null){
            return false;
        }
        if (!believedRanking.containsKey(creature) || !actualRanking.containsKey(creature)){
            return false;
        }
        return believedRanking.get(creature).equals(actualRanking.get(creature));
    }

    public void setBelievedRanking(Map<String, Integer> believedRanking) {
        if (believedRanking == null) {
            this.believedRanking = new HashMap<>();
        } else {
            this.believedRanking = believedRanking;
        }
    }

    public Map<String, Integer> getBelievedRanking() {
        return believedRanking;
    }

}