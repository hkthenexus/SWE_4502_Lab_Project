package rii.car.models;

import rii.car.RoadsterCar;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public class PorscheBoxster extends RoadsterCar {
    public PorscheBoxster(EngineBehavior e, TurbochargerBehavior t) { super(e, t); }
    @Override protected String modelName() { return "Porsche Boxster"; }
}
