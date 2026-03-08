package rii.race;

import rii.model.NOSType;
import rii.player.Player;
import rii.track.Track;

public class SprintRace extends Race {
    public SprintRace(Player player, NOSType nosChoice) {
        super(player, nosChoice);
    }

    @Override
    protected void finishLine(Track track) {
        System.out.println("Finish line rule: Sprint -> end of track.");
        track.finishLineSprint();
    }
}
