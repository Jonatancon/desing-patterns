Feature: Enemy spawn according to zone

  Scenario Outline: Spawning enemies in different zones
    Given I am in "<zone>"
    When the system spawns an enemy
    Then the enemy type should be "<enemyType>"

    Examples:
      | zone     | enemyType      |
      | Limgrave | GodrickSoldier |
      | Caelid   | RottenDog      |
