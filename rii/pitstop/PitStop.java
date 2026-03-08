package rii.pitstop;

import rii.car.Car;
import rii.decorator.ResonacNOS;
import rii.decorator.SemaNOS;
import rii.model.NOSType;

public final class PitStop {
    private PitStop() {}

    // Decorator application happens here: runtime “upgrade”
    public static Car addNos(Car currentCar, NOSType type) {
        System.out.println("Entering pit stop... installing NOS: " + type);

        return switch (type) {
            case RESONAC -> new ResonacNOS(currentCar);
            case SEMA -> new SemaNOS(currentCar);
        };
    }
}
