package rii.car;

import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;

public abstract class Car {
    private EngineBehavior engineBehavior;
    private TurbochargerBehavior turbochargerBehavior;

    protected Car(EngineBehavior engineBehavior, TurbochargerBehavior turbochargerBehavior) {
        this.engineBehavior = engineBehavior;
        this.turbochargerBehavior = turbochargerBehavior;
    }

    // Strategy: runtime swapping
    public void setEngineBehavior(EngineBehavior engineBehavior) {
        this.engineBehavior = engineBehavior;
        System.out.println("Engine updated at runtime -> " + engineBehavior.name());
    }

    public void setTurbochargerBehavior(TurbochargerBehavior turbochargerBehavior) {
        this.turbochargerBehavior = turbochargerBehavior;
        System.out.println("Turbo updated at runtime -> " + turbochargerBehavior.name());
    }

    public EngineBehavior getEngineBehavior() { return engineBehavior; }
    public TurbochargerBehavior getTurbochargerBehavior() { return turbochargerBehavior; }

    // Print-only skeleton methods (per assumptions)
    public void start() { System.out.println("Car started."); }
    public void accelerate() {
        System.out.println("Car accelerating...");
        engineBehavior.run();
        turbochargerBehavior.boost();
    }
    public void stop() { System.out.println("Car stopped."); }

    // Each child “shows car information”
    public abstract void carInfo();
}
