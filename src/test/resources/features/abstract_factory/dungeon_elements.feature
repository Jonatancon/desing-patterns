Feature: Dungeon elements depend on zone

  Scenario Outline: Exploring a dungeon in different zones
    Given I am exploring a dungeon in "<zone>"
    When I generate the dungeon elements
    Then the enemy type should be "<enemyType>"
    And the chest type should be "<chestType>"
    And the trap type should be "<trapType>"

    Examples:
      | zone     | enemyType      | chestType        | trapType         |
      | Limgrave | LimgraveEnemy  | LimgraveChest    | LimgraveTrap     |
      | Caelid   | CaelidEnemy    | CaelidChest      | CaelidTrap       |
