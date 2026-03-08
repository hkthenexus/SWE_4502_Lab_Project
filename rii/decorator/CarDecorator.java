package rii.decorator;

import rii.car.Car;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public abstract class CarDecorator extends Car {
    protected final Car wrapped;

    protected CarDecorator(Car wrapped) {
        // super needs an engine/turbo, but we delegate everything to wrapped anyway
        super(wrapped.getEngineBehavior(), wrapped.getTurbochargerBehavior());
        this.wrapped = wrapped;
    }

    @Override public void start() { wrapped.start(); }

    @Override public void accelerate() { wrapped.accelerate(); }

    @Override public void stop() { wrapped.stop(); }

    @Override public void carInfo() { wrapped.carInfo(); }

    // Important: keep Strategy behavior swaps working on the real wrapped car
    @Override
    public void setEngineBehavior(EngineBehavior engineBehavior) {
        wrapped.setEngineBehavior(engineBehavior);
    }

    @Override
    public void setTurbochargerBehavior(TurbochargerBehavior turbochargerBehavior) {
        wrapped.setTurbochargerBehavior(turbochargerBehavior);
    }

    @Override
    public EngineBehavior getEngineBehavior() { return wrapped.getEngineBehavior(); }

    @Override
    public TurbochargerBehavior getTurbochargerBehavior() { return wrapped.getTurbochargerBehavior(); }
}
