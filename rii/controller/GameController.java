package rii.controller;

import rii.factory.RaceFactory;
import rii.race.Race;
import rii.service.GameConfigurator;
import rii.ui.ConsoleUI;

public class GameController {
    private final ConsoleUI ui;
    private final GameConfigurator configurator;
    private final RaceFactory raceFactory;

    public GameController(ConsoleUI ui, GameConfigurator configurator, RaceFactory raceFactory) {
        this.ui = ui;
        this.configurator = configurator;
        this.raceFactory = raceFactory;
    }

    public void run() {
        ui.printTitle();

        var result = configurator.configurePlayer();

        ui.printPlayerInfoHeader();
        result.player().playerInfo();

        Race race = raceFactory.createRace(result.player(), result.raceType(), result.nosChoice());

        ui.printRaceStart();
        race.race();
        ui.printGameOver();
    }
}
