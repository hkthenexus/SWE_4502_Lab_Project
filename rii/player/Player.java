package rii.player;

import rii.car.Car;
import rii.model.RaceType;
import rii.track.Track;

public final class Player {
    private static volatile Player instance; // safe publication (double-checked locking)

    private Car car;
    private Track track;
    private RaceType raceType;

    // Singleton: prevent external construction
    private Player() {}

    public static Player getInstance() {
        if (instance == null) {
            synchronized (Player.class) {
                if (instance == null) {
                    instance = new Player();
                }
            }
        }
        return instance;
    }

    public Car getCar() { return car; }
    public Track getTrack() { return track; }
    public RaceType getRaceType() { return raceType; }

    public void setCar(Car car) { this.car = car; }
    public void setTrack(Track track) { this.track = track; }
    public void setRaceType(RaceType raceType) { this.raceType = raceType; }

    public void playerInfo() {
        System.out.println("Player configured:");
        if (car != null) car.carInfo();
        if (track != null) track.trackInfo();
        if (raceType != null) System.out.println("Race type: " + raceType);
    }
}
