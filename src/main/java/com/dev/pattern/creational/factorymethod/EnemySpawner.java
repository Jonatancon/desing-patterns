package com.dev.pattern.creational.factorymethod;

public abstract class EnemySpawner {

    protected abstract Enemy createEnemy();

    public Enemy spawnEnemy() {
        Enemy enemy = createEnemy();
        System.out.println("Spawning enemy in the world...");
        enemy.attack();
        return enemy;
    }
}
