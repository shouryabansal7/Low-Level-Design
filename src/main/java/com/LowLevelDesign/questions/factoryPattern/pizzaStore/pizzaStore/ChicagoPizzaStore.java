package com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizzaStore;

import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.ChicagoStylePizza;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.MargharitaPizza;
import com.LowLevelDesign.questions.factoryPattern.pizzaStore.pizza.Pizza;

public class ChicagoPizzaStore extends PizzaStore{

    @Override
    Pizza createPizza(String type) {
        if(type.equals("ChicagoStyle")){
            return new ChicagoStylePizza();
        }else{
            return new MargharitaPizza();
        }
    }

}
