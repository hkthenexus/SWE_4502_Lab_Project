package rii.factory;

import rii.model.EngineType;
import rii.model.TurboType;
import rii.strategy.EngineBehavior;
import rii.strategy.TurbochargerBehavior;
import rii.strategy.engines.V12Engine;
import rii.strategy.engines.V6Engine;
import rii.strategy.engines.V8Engine;
import rii.strategy.turbos.AlpineTurbo;
import rii.strategy.turbos.CumminsTurbo;
import rii.strategy.turbos.HoneywellTurbo;

public final class PartsFactory {
    private PartsFactory() {}

    public static EngineBehavior engine(EngineType type) {
        return switch (type) {
            case V6 -> new V6Engine();
            case V8 -> new V8Engine();
            case V12 -> new V12Engine();
        };
    }

    public static TurbochargerBehavior turbo(TurboType type) {
        return switch (type) {
            case ALPINE -> new AlpineTurbo();
            case CUMMINS -> new CumminsTurbo();
            case HONEYWELL -> new HoneywellTurbo();
        };
    }
}
