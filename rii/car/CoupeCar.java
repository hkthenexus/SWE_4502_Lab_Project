package rii.car;

import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public abstract class CoupeCar extends Car {
    protected CoupeCar(EngineBehavior e, TurbochargerBehavior t) { super(e, t); }
    protected String category() { return "Coupe"; }
    protected abstract String modelName();

    @Override
    public void carInfo() {
        System.out.println("Car: " + modelName() + " | Category: " + category()
                + " | Engine: " + getEngineBehavior().name()
                + " | Turbo: " + getTurbochargerBehavior().name());
    }
}
