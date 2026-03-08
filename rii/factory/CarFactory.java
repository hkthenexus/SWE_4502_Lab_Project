package rii.factory;

import rii.car.Car;
import rii.model.CarModel;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public interface CarFactory {
    Car createCar(CarModel model, EngineBehavior engine, TurbochargerBehavior turbo);
}
