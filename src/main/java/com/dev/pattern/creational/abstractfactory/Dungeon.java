package com.dev.pattern.creational.abstractfactory;

import com.dev.pattern.creational.factorymethod.Enemy;

public class Dungeon {
    private final ZoneFactory factory;

    public Dungeon(ZoneFactory factory) {
        this.factory = factory;
    }

    public void explore() {
        Enemy enemy = factory.createEnemy();
        Chest chest = factory.createChest();
        Trap trap = factory.createTrap();

        enemy.attack();
        chest.open();
        trap.trigger();
    }
}
