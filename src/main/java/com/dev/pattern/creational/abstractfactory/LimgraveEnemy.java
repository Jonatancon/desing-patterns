package com.dev.pattern.creational.abstractfactory;

import com.dev.pattern.creational.factorymethod.Enemy;

public class LimgraveEnemy implements Enemy {
    public void attack() {
        System.out.println("Limgrave enemy strikes with sword!");
    }
}
