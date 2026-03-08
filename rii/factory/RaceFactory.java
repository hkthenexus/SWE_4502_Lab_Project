package rii.factory;

import rii.model.NOSType;
import rii.model.RaceType;
import rii.player.Player;
import rii.race.CircuitRace;
import rii.race.Race;
import rii.race.SprintRace;

public class RaceFactory {
    public Race createRace(Player player, RaceType raceType, NOSType nosChoice) {
        return switch (raceType) {
            case SPRINT -> new SprintRace(player, nosChoice);
            case CIRCUIT -> new CircuitRace(player, nosChoice);
        };
    }
}
