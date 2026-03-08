package rii.race;

import rii.model.NOSType;
import rii.player.Player;
import rii.track.Track;

public class CircuitRace extends Race {
    public CircuitRace(Player player, NOSType nosChoice) {
        super(player, nosChoice);
    }

    @Override
    protected void finishLine(Track track) {
        System.out.println("Finish line rule: Circuit -> start of track (circular).");
        track.finishLineCircuit();
    }
}
