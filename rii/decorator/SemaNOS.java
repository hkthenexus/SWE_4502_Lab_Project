package rii.decorator;

import rii.car.Car;

public class SemaNOS extends CarDecorator {
    public SemaNOS(Car wrapped) { super(wrapped); }

    @Override
    public void accelerate() {
        super.accelerate();
        System.out.println("NOS activated: Sema! +High boost");
    }

    @Override
    public void carInfo() {
        super.carInfo();
        System.out.println("Addon: Sema NOS");
    }
}
