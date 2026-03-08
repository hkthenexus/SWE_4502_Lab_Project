package rii.strategy.turbos;

import rii.strategy.TurbochargerBehavior;

public class HoneywellTurbo implements TurbochargerBehavior {
    @Override public String name() { return "Honeywell"; }
    @Override public void boost() { System.out.println("Turbo boost engaged: Honeywell"); }
}