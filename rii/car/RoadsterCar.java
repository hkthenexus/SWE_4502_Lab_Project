package rii.car;

import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public abstract class RoadsterCar extends Car {
    protected RoadsterCar(EngineBehavior e, TurbochargerBehavior t) { super(e, t); }
    protected String category() { return "Roadster"; }
    protected abstract String modelName();

    @Override
    public void carInfo() {
        System.out.println("Car: " + modelName() + " | Category: " + category()
                + " | Engine: " + getEngineBehavior().name()
                + " | Turbo: " + getTurbochargerBehavior().name());
    }
}