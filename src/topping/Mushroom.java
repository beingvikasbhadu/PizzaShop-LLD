package topping;

import pizza.BasePizza;

public class Mushroom extends Topping{
    public Mushroom(BasePizza obj)
    {
        super(obj);
    }
    @Override
    public int cost() {
        return pizza.cost()+30;
    }
}
