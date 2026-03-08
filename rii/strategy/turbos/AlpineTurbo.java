package rii.strategy.turbos;

import rii.strategy.TurbochargerBehavior;

public class AlpineTurbo implements TurbochargerBehavior {
    @Override public String name() { return "Alpine"; }
    @Override public void boost() { System.out.println("Turbo boost engaged: Alpine"); }
}
