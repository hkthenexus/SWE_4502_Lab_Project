package rii;

import rii.controller.GameController;
import rii.factory.RaceFactory;
import rii.service.GameConfigurator;
import rii.ui.ConsoleUI;

import java.util.Scanner;

public class Rii {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ConsoleUI ui = new ConsoleUI(sc);
            GameConfigurator configurator = new GameConfigurator(ui);
            RaceFactory raceFactory = new RaceFactory();

            GameController controller = new GameController(ui, configurator, raceFactory);
            controller.run();
        }
    }
}
