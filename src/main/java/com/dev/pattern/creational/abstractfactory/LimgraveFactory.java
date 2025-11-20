package com.dev.pattern.creational.abstractfactory;

import com.dev.pattern.creational.factorymethod.Enemy;

public class LimgraveFactory implements ZoneFactory {
    public Enemy createEnemy() {
        return new LimgraveEnemy();
    }

    public Chest createChest() {
        return new LimgraveChest();
    }

    public Trap createTrap() {
        return new LimgraveTrap();
    }
}
