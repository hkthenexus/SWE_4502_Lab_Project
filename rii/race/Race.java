package rii.race;

import rii.car.Car;
import rii.model.NOSType;
import rii.pitstop.PitStop;
import rii.player.Player;
import rii.track.Track;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.TimeZone;

public abstract class Race {
    protected final Player player;
    protected final Random random = new Random();

    // If null => no pit stop; if set => we will decorate the car during runtime
    private final NOSType nosChoice;

    protected Race(Player player, NOSType nosChoice) {
        this.player = player;
        this.nosChoice = nosChoice;
    }

    // Template Method (must be final) with the required steps
    public final void race() {
        Car car = player.getCar();
        Track track = player.getTrack();

        car.carInfo();                 // a) :contentReference[oaicite:3]{index=3}
        track.trackInfo();             // b) :contentReference[oaicite:4]{index=4}

        startCar(car);                 // c) :contentReference[oaicite:5]{index=5}
        startLine(track);              // d) :contentReference[oaicite:6]{index=6}

        accelerateCar(car);            // e) :contentReference[oaicite:7]{index=7}

        Car nosCar = pitStop(car);     // f) :contentReference[oaicite:8]{index=8}
        applyNos(nosCar);              // g) :contentReference[oaicite:9]{index=9}

        finishLine(track);             // h) :contentReference[oaicite:10]{index=10}
        stopCar(nosCar);               // i) :contentReference[oaicite:11]{index=11}

        lapTime();                     // j) :contentReference[oaicite:12]{index=12}
        endGame();
    }

    // “Generalized” steps (default implementations)
    protected void startCar(Car car) {
        System.out.println("Starting the car...");
        car.start();
    }

    protected void startLine(Track track) {
        System.out.println("Moving to start line...");
        track.startLine();
    }

    protected void accelerateCar(Car car) {
        System.out.println("Accelerating...");
        car.accelerate();
    }

    // Decorator step: optionally add NOS at runtime
    protected Car pitStop(Car car) {
        if (nosChoice == null) {
            System.out.println("Skipping pit stop (no NOS).");
            return car;
        }
        return PitStop.addNos(car, nosChoice);
    }

    protected void applyNos(Car car) {
        System.out.println("Applying NOS (if installed)...");
        // Trigger the NOS effect via accelerate (decorators add extra print)
        car.accelerate();
    }

    // This is the “varying” step: Sprint vs Circuit
    protected abstract void finishLine(Track track);

    protected void stopCar(Car car) {
        System.out.println("Stopping the car...");
        car.stop();
    }

    // Random time formatted with SimpleDateFormat + Random
    protected void lapTime() {
        // random seconds in a day (0..86399)
        int seconds = random.nextInt(24 * 60 * 60);
        Date d = new Date(seconds * 1000L);

        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("UTC")); // stable formatting
        System.out.println("Lap time: " + sdf.format(d));
    }

    protected void endGame() {
        System.out.println("Race completed. End game.");
    }
}
