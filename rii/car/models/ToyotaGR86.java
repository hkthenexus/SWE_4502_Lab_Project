package rii.car.models;

import rii.car.CoupeCar;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public class ToyotaGR86 extends CoupeCar {
    public ToyotaGR86(EngineBehavior e, TurbochargerBehavior t) { super(e, t); }
    @Override protected String modelName() { return "Toyota GR86"; }
}
