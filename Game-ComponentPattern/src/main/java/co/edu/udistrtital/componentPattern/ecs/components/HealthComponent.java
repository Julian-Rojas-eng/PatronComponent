package co.edu.udistrtital.componentPattern.ecs.components;

import co.edu.udistrtital.componentPattern.ecs.Component;
import co.edu.udistrtital.componentPattern.ecs.Entity;

/**
 * Componente que maneja la salud de una entidad.
 */
public class HealthComponent implements Component {

    private Entity parent;
    private int maxHealth;
    private int currentHealth;
    private int regenPerTick;

    public HealthComponent(Entity parent, int maxHealth, int initialHealth, int regenPerTick) {
        this.parent = parent;
        this.maxHealth = maxHealth;
        this.currentHealth = initialHealth;
        this.regenPerTick = regenPerTick;
    }

    /**
     * Aplica daño a la entidad.
     * @param amount cantidad de daño.
     */
    public void receiveDamage(int amount) {
        currentHealth -= amount;
        if (currentHealth < 0) {
            currentHealth = 0;
        }
        System.out.println("  [Health] " + parent.getName() +
                " recibe " + amount + " de danio. Vida: " + currentHealth + "/" + maxHealth);
    }

    /**
     * Regenera vida hasta el máximo permitido.
     * @param amount cantidad a regenerar.
     */
    public void heal(int amount) {
        currentHealth += amount;
        if (currentHealth > maxHealth) {
            currentHealth = maxHealth;
        }
    }

    @Override
    public void update() {
        if (regenPerTick > 0 && currentHealth > 0 && currentHealth < maxHealth) {
            heal(regenPerTick);
            System.out.println("  [Health] " + parent.getName() +
                    " regenera " + regenPerTick + " de vida. Vida: " +
                    currentHealth + "/" + maxHealth);
        } else {
            System.out.println("  [Health] " + parent.getName() +
                    " esta con vida: " + currentHealth + "/" + maxHealth);
        }
    }

    @Override
    public Entity getParent() {
        return parent;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }
}

