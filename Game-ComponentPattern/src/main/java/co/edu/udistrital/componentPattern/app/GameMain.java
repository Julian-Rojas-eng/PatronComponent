package co.edu.udistrital.componentPattern.app;

import co.edu.udistrtital.componentPattern.ecs.Entity;
import co.edu.udistrtital.componentPattern.ecs.components.AttackComponent;
import co.edu.udistrtital.componentPattern.ecs.components.HealthComponent;
import co.edu.udistrtital.componentPattern.ecs.components.MovementComponent;

/**
 * Clase principal que crea el escenario y simula varios ticks.
 */
public class GameMain {

    public static void main(String[] args) {

        // Crear entidades
        Entity player = new Entity("Jugador");
        Entity enemy = new Entity("Enemigo");

        // Componentes del jugador
        MovementComponent playerMovement =
                new MovementComponent(player, 0, 0, 1, 0); // se mueve en X
        HealthComponent playerHealth =
                new HealthComponent(player, 100, 80, 2); // regenera 2 por tick
        AttackComponent playerAttack =
                new AttackComponent(player, enemy, 15); // daña al enemigo

        player.addComponent(playerMovement);
        player.addComponent(playerHealth);
        player.addComponent(playerAttack);

        // Componentes del enemigo
        MovementComponent enemyMovement =
                new MovementComponent(enemy, 5, 5, -1, 0); // se mueve hacia el jugador
        HealthComponent enemyHealth =
                new HealthComponent(enemy, 60, 60, 1); // regenera 1 por tick

        enemy.addComponent(enemyMovement);
        enemy.addComponent(enemyHealth);

        // Simular varios ticks
        int totalTicks = 5;
        for (int tick = 1; tick <= totalTicks; tick++) {
            System.out.println("===== TICK " + tick + " =====");
            player.update();
            enemy.update();
            System.out.println();
        }
    }
}

