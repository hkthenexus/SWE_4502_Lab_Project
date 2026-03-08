package rii.factory;

import rii.car.Car;
import rii.car.models.Ferrari812;
import rii.car.models.PorscheBoxster;
import rii.model.CarModel;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public class RoadsterCarFactory implements CarFactory {
    public static final RoadsterCarFactory INSTANCE = new RoadsterCarFactory();
    private RoadsterCarFactory() {}
    @Override
    public Car createCar(CarModel model, EngineBehavior engine, TurbochargerBehavior turbo) {
        return switch (model) {
            case PORSCHE_BOXSTER -> new PorscheBoxster(engine, turbo);
            case FERRARI_812 -> new Ferrari812(engine, turbo);
            default -> throw new IllegalArgumentException("Not a Roadster model: " + model);
        };
    }
}