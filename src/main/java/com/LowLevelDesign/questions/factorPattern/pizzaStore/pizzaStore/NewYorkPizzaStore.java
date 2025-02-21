package com.LowLevelDesign.questions.factorPattern.pizzaStore.pizzaStore;

import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizza.MargharitaPizza;
import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizza.PepperoniPizza;
import com.LowLevelDesign.questions.factorPattern.pizzaStore.pizza.Pizza;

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
