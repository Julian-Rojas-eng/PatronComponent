package co.edu.udistrtital.componentPattern.ecs.components;

import co.edu.udistrtital.componentPattern.ecs.Component;
import co.edu.udistrtital.componentPattern.ecs.Entity;

/**
 * Componente que permite atacar a otra entidad usando su HealthComponent.
 */
public class AttackComponent implements Component {

    private Entity parent;
    private Entity target;
    private int damagePerHit;

    public AttackComponent(Entity parent, Entity target, int damagePerHit) {
        this.parent = parent;
        this.target = target;
        this.damagePerHit = damagePerHit;
    }

    @Override
    public void update() {
        if (target == null) {
            System.out.println("  [Attack] " + parent.getName() +
                    " no tiene objetivo asignado.");
            return;
        }

        HealthComponent targetHealth = target.getComponent(HealthComponent.class);
        if (targetHealth == null) {
            System.out.println("  [Attack] " + parent.getName() +
                    " intenta atacar a " + target.getName() +
                    " pero el objetivo no tiene HealthComponent.");
            return;
        }

        if (targetHealth.getCurrentHealth() <= 0) {
            System.out.println("  [Attack] " + parent.getName() +
                    " no ataca porque " + target.getName() + " ya esta sin vida.");
            return;
        }

        System.out.println("  [Attack] " + parent.getName() +
                " ataca a " + target.getName() +
                " causando " + damagePerHit + " de danio.");
        targetHealth.receiveDamage(damagePerHit);
    }

    @Override
    public Entity getParent() {
        return parent;
    }
}

