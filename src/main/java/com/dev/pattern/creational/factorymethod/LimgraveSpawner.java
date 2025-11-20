package com.dev.pattern.creational.factorymethod;

public class LimgraveSpawner extends EnemySpawner {
    @Override
    protected Enemy createEnemy() {
        return new GodrickSoldier();
    }
}
