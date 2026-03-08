package rii.service;

import rii.factory.*;
import rii.model.*;
import rii.player.Player;
import rii.track.Track;
import rii.ui.ConsoleUI;

public class GameConfigurator {
    private final ConsoleUI ui;

    public GameConfigurator(ConsoleUI ui) {
        this.ui = ui;
    }

    public ConfigResult configurePlayer() {
        Player player = Player.getInstance();

        ui.printSection("Car Selection");
        CarModel carModel = ui.chooseCarModel();
        EngineType engineType = ui.chooseEngineType();
        TurboType turboType = ui.chooseTurboType();

        var engine = PartsFactory.engine(engineType);
        var turbo = PartsFactory.turbo(turboType);

        CarFactory carFactory = switch (carModel.category) {
            case COUPE -> CoupeCarFactory.INSTANCE;
            case ROADSTER -> RoadsterCarFactory.INSTANCE;
        };

        var car = carFactory.createCar(carModel, engine, turbo);
        player.setCar(car);

        ui.printSection("Track Selection");
        TrackType trackType = ui.chooseTrackType();
        Track track = TrackFactory.create(trackType);
        player.setTrack(track);

        ui.printSection("Race Type");
        RaceType raceType = ui.chooseRaceType();
        player.setRaceType(raceType);

        ui.printSection("Pit Stop / NOS");
        NOSType nosChoice = ui.chooseNosOrNone();

        return new ConfigResult(player, raceType, nosChoice);
    }

    public record ConfigResult(Player player, RaceType raceType, NOSType nosChoice) {}
}
