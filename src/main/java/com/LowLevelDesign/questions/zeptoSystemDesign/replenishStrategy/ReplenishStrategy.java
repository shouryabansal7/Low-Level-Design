package com.LowLevelDesign.questions.zeptoSystemDesign.replenishStrategy;

import com.LowLevelDesign.questions.zeptoSystemDesign.inventoryStore.InventoryManager;

import java.util.Map;

public interface ReplenishStrategy {
    void replenish(InventoryManager manager, Map<Integer,Integer> itemsToReplenish);
}
