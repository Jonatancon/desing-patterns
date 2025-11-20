package com.dev.pattern.creational.abstractfactory;

import com.dev.pattern.creational.factorymethod.Enemy;

public class CaelidFactory implements ZoneFactory {
    public Enemy createEnemy() {
        return new CaelidEnemy();
    }

    public Chest createChest() {
        return new CaelidChest();
    }

    public Trap createTrap() {
        return new CaelidTrap();
    }
}
