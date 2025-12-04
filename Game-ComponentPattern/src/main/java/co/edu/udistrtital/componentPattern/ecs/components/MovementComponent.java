package co.edu.udistrtital.componentPattern.ecs.components;

import co.edu.udistrtital.componentPattern.ecs.Component;
import co.edu.udistrtital.componentPattern.ecs.Entity;

/**
 * Componente que maneja la posición y el movimiento de una entidad.
 */
public class MovementComponent implements Component {

    private Entity parent;
    private int x;
    private int y;
    private int dx;
    private int dy;

    public MovementComponent(Entity parent, int startX, int startY, int dx, int dy) {
        this.parent = parent;
        this.x = startX;
        this.y = startY;
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void update() {
        x += dx;
        y += dy;
        System.out.println("  [Movement] " + parent.getName() +
                " se mueve a posicion (" + x + ", " + y + ")");
    }

    @Override
    public Entity getParent() {
        return parent;
    }
}

