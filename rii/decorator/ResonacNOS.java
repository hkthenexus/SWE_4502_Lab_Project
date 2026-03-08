package rii.decorator;

import rii.car.Car;

public class ResonacNOS extends CarDecorator {
    public ResonacNOS(Car wrapped) { super(wrapped); }

    @Override
    public void accelerate() {
        super.accelerate();
        System.out.println("NOS activated: Resonac! +Burst acceleration");
    }

    @Override
    public void carInfo() {
        super.carInfo();
        System.out.println("Addon: Resonac NOS");
    }
}