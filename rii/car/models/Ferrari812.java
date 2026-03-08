package rii.car.models;

import rii.car.RoadsterCar;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public class Ferrari812 extends RoadsterCar {
    public Ferrari812(EngineBehavior e, TurbochargerBehavior t) { super(e, t); }
    @Override protected String modelName() { return "Ferrari 812"; }
}
