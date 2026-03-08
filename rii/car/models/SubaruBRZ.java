package rii.car.models;

import rii.car.CoupeCar;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public class SubaruBRZ extends CoupeCar {
    public SubaruBRZ(EngineBehavior e, TurbochargerBehavior t) { super(e, t); }
    @Override protected String modelName() { return "Subaru BRZ"; }
}
