package rii.strategy.engines;

import rii.strategy.EngineBehavior;

public class V8Engine implements EngineBehavior {
    @Override public String name() { return "V8"; }
    @Override public void run() { System.out.println("Engine running: V8"); }
}
