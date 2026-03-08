package rii.ui;

import rii.model.*;

import java.util.Scanner;

public class ConsoleUI {
    private final Scanner sc;

    public ConsoleUI(Scanner sc) {
        this.sc = sc;
    }

    public void printTitle() {
        System.out.println("=== Welcome to Rii Racing ===");
    }

    public void printSection(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    public CarModel chooseCarModel() {
        return InputUtil.chooseEnum(sc, "Choose a car:", CarModel.class);
    }

    public EngineType chooseEngineType() {
        return InputUtil.chooseEnum(sc, "Choose an engine:", EngineType.class);
    }

    public TurboType chooseTurboType() {
        return InputUtil.chooseEnum(sc, "Choose a turbocharger:", TurboType.class);
    }

    public TrackType chooseTrackType() {
        return InputUtil.chooseEnum(sc, "Choose a track:", TrackType.class);
    }

    public RaceType chooseRaceType() {
        return InputUtil.chooseEnum(sc, "Choose race type:", RaceType.class);
    }

    public NOSType chooseNosOrNone() {
        while (true) {
            System.out.print("Do you want to install NOS in a pit stop? (y/n): ");
            String ans = sc.nextLine().trim().toLowerCase();
            if (ans.equals("n")) return null;
            if (ans.equals("y")) return InputUtil.chooseEnum(sc, "Choose NOS type:", NOSType.class);
            System.out.println("Invalid input. Please enter y or n.\n");
        }
    }

    public void printPlayerInfoHeader() {
        System.out.println("\nPlayer configured:");
    }

    public void printRaceStart() {
        System.out.println("\n=== Race Start ===\n");
    }

    public void printGameOver() {
        System.out.println("\n=== Game Over ===");
    }
}