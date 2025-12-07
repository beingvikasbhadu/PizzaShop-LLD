package topping;

import pizza.BasePizza;

public abstract class Topping  extends BasePizza {
    protected  BasePizza pizza;

    public Topping(BasePizza obj)
    {
        this.pizza=obj;
    }

}
