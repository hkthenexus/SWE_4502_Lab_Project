package rii.model;

public enum CarModel {
    TOYOTA_GR86(CarCategory.COUPE),
    SUBARU_BRZ(CarCategory.COUPE),
    PORSCHE_BOXSTER(CarCategory.ROADSTER),
    FERRARI_812(CarCategory.ROADSTER);

    public final CarCategory category;
    CarModel(CarCategory category) { this.category = category; }
}
