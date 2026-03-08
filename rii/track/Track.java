package rii.track;

import rii.model.TrackType;

public abstract class Track {
    private final TrackType type;

    protected Track(TrackType type) {
        this.type = type;
    }

    public TrackType getType() {
        return type;
    }

    public void trackInfo() {
        System.out.println("Track: " + type);
    }

    // used by Race Template steps
    public void startLine() {
        System.out.println("Start line: at the start of the track.");
    }

    public void finishLineSprint() {
        System.out.println("Finish line (Sprint): at the end of the track.");
    }

    public void finishLineCircuit() {
        System.out.println("Finish line (Circuit): same as start line (circular track).");
    }
}
