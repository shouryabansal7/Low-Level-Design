package com.LowLevelDesign.questions.snakeLadder;

import lombok.Data;
import lombok.Getter;

import java.util.Map;

@Data
@Getter
public class Ladder {

    Map<Integer,Integer> ladder;

    public Ladder(Map<Integer, Integer> ladder) {
        this.ladder = ladder;
    }

    public Map<Integer, Integer> getLadder() {
        return ladder;
    }
}