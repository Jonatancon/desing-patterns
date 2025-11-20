package com.dev.pattern.creational.factorymethod;

public class RottenDog implements Enemy {
    @Override
    public void attack() {
        System.out.println("Rotten Dog bites viciously!");
    }
}
