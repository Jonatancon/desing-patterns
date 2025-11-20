package com.dev.pattern.creational.abstractfactory;

import com.dev.pattern.creational.factorymethod.Enemy;

public interface ZoneFactory {
    Enemy createEnemy();
    Chest createChest();
    Trap createTrap();
}
