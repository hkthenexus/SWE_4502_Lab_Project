package rii.strategy.engines;

import rii.strategy.EngineBehavior;

public class V12Engine implements EngineBehavior {
    @Override public String name() { return "V12"; }
    @Override public void run() { System.out.println("Engine running: V12"); }
}
