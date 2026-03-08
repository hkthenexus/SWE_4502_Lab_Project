package rii.strategy.turbos;

import rii.strategy.TurbochargerBehavior;

public class CumminsTurbo implements TurbochargerBehavior {
    @Override public String name() { return "Cummins"; }
    @Override public void boost() { System.out.println("Turbo boost engaged: Cummins"); }
}
