package topping;

import pizza.BasePizza;

public class ExtraCheese extends Topping {

    public ExtraCheese(BasePizza obj) {
        super(obj);
    }

    @Override
    public int cost() {
        return pizza.cost()+20;
    }
}
