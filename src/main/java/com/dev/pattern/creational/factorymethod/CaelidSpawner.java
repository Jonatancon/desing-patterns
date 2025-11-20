package com.dev.pattern.creational.factorymethod;

public class CaelidSpawner extends EnemySpawner {
    @Override
    protected Enemy createEnemy() {
        return new RottenDog();
    }
}
