package rii.factory;

import rii.model.TrackType;
import rii.track.*;

public final class TrackFactory {
    private TrackFactory() {}

    public static Track create(TrackType type) {
        return switch (type) {
            case BLUE_MOON_BAY_SPEEDWAY_USA -> new BlueMoonBaySpeedwayUSA();
            case BB_RACEWAY_JAPAN -> new BBRacewayJapan();
            case SPA_FRANCORCHAMPS_GERMANY -> new SpaFrancorchampsGermany();
        };
    }
}
