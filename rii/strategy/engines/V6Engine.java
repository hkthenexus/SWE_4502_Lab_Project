package rii.strategy.engines;

import rii.strategy.EngineBehavior;

public class V6Engine implements EngineBehavior {
    @Override public String name() { return "V6"; }
    @Override public void run() { System.out.println("Engine running: V6"); }
}
