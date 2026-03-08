package rii.factory;

import rii.car.Car;
import rii.car.models.SubaruBRZ;
import rii.car.models.ToyotaGR86;
import rii.model.CarModel;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public class CoupeCarFactory implements CarFactory {

    public static final CoupeCarFactory INSTANCE = new CoupeCarFactory();
    private CoupeCarFactory() {}

    @Override
    public Car createCar(CarModel model, EngineBehavior engine, TurbochargerBehavior turbo) {
        return switch (model) {
            case TOYOTA_GR86 -> new ToyotaGR86(engine, turbo);
            case SUBARU_BRZ -> new SubaruBRZ(engine, turbo);
            default -> throw new IllegalArgumentException("Not a Coupe model: " + model);
        };
    }
}
