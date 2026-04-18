package com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizzaStore;

import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.MargharitaPizza;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.PepperoniPizza;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.Pizza;

public class NewYorkPizzaStore extends PizzaStore{

    @Override
    Pizza createPizza(String type) {
        if(type.equals("Margharita")){
            return new MargharitaPizza();
        }else{
            return new PepperoniPizza();
        }
    }
}
