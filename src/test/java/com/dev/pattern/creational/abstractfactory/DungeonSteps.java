package com.dev.pattern.creational.abstractfactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.dev.pattern.creational.factorymethod.Enemy;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class DungeonSteps {

    private ZoneFactory factory;
    private Enemy enemy;
    private Chest chest;
    private Trap trap;

    @Given("I am exploring a dungeon in {string}")
    public void i_am_exploring_a_dungeon_in(String zone) {
        switch (zone) {
            case "Limgrave":
                factory = new LimgraveFactory();
                break;
            case "Caelid":
                factory = new CaelidFactory();
                break;
            default:
                throw new IllegalArgumentException("Unknown zone: " + zone);
        }
    }

    @When("I generate the dungeon elements")
    public void i_generate_the_dungeon_elements() {
        enemy = factory.createEnemy();
        chest = factory.createChest();
        trap  = factory.createTrap();
    }

    @Then("the enemy type should be {string}")
    public void the_enemy_type_should_be(String expectedEnemyType) {
        String actual = enemy.getClass().getSimpleName();
        assertEquals(expectedEnemyType, actual);
    }

    @Then("the chest type should be {string}")
    public void the_chest_type_should_be(String expectedChestType) {
        String actual = chest.getClass().getSimpleName();
        assertEquals(expectedChestType, actual);
    }

    @Then("the trap type should be {string}")
    public void the_trap_type_should_be(String expectedTrapType) {
        String actual = trap.getClass().getSimpleName();
        assertEquals(expectedTrapType, actual);
    }
}
