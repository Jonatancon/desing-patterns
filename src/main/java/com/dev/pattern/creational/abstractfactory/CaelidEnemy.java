package com.dev.pattern.creational.abstractfactory;

import com.dev.pattern.creational.factorymethod.Enemy;

public class CaelidEnemy implements Enemy {
    public void attack() {
        System.out.println("Caelid rotten beast attacks viciously!");
    }
}
