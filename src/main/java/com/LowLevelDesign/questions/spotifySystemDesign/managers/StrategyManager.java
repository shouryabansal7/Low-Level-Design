package com.LowLevelDesign.questions.spotifySystemDesign.managers;

import com.LowLevelDesign.questions.spotifySystemDesign.enums.PlayStrategyType;
import com.LowLevelDesign.questions.spotifySystemDesign.strategies.CustomQueueStrategy;
import com.LowLevelDesign.questions.spotifySystemDesign.strategies.PlayStrategy;
import com.LowLevelDesign.questions.spotifySystemDesign.strategies.RandomPlayStrategy;
import com.LowLevelDesign.questions.spotifySystemDesign.strategies.SequentialPlayStrategy;

public class StrategyManager {
    private static StrategyManager instance = null;
    private SequentialPlayStrategy sequentialStrategy;
    private RandomPlayStrategy randomStrategy;
    private CustomQueueStrategy customQueueStrategy;

    private StrategyManager() {
        sequentialStrategy = new SequentialPlayStrategy();
        randomStrategy = new RandomPlayStrategy();
        customQueueStrategy = new CustomQueueStrategy();
    }

    public static synchronized StrategyManager getInstance() {
        if (instance == null) {
            instance = new StrategyManager();
        }
        return instance;
    }

    public PlayStrategy getStrategy(PlayStrategyType type) {
        if (type == PlayStrategyType.SEQUENTIAL) {
            return sequentialStrategy;
        } else if (type == PlayStrategyType.RANDOM) {
            return randomStrategy;
        } else {
            return customQueueStrategy;
        }
    }
}
