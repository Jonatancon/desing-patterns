package com.dev.pattern.creational.factorymethod;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnemySpawnSteps {
    private EnemySpawner spawner;
    private Enemy spawnedEnemy;

    @Given("I am in {string}")
    public void i_am_in_zone(String zone) {
        switch (zone) {
            case "Limgrave":
                spawner = new LimgraveSpawner();
                break;
            case "Caelid":
                spawner = new CaelidSpawner();
                break;
            default:
                throw new IllegalArgumentException("Unknown zone: " + zone);
        }
    }

    @When("the system spawns an enemy")
    public void the_system_spawns_an_enemy() {
        spawnedEnemy = spawner.spawnEnemy();
    }

    @Then("the enemy type should be {string}")
    public void the_enemy_type_should_be(String expectedType) {
        String actualType = spawnedEnemy.getClass().getSimpleName();
        assertEquals(expectedType, actualType);
    }
}
