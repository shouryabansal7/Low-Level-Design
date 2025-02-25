package com.LowLevelDesign.questions.snakeLadder;

import lombok.Data;
import lombok.Getter;

import java.util.Map;

@Data
@Getter
public class Snakes {

    Map<Integer,Integer> snakes;

    public Map<Integer, Integer> getSnakes() {
        return snakes;
    }

    public Snakes(Map<Integer, Integer> snakes) {
        this.snakes = snakes;
    }
}
