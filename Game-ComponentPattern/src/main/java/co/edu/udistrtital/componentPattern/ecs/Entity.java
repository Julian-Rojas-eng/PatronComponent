package co.edu.udistrtital.componentPattern.ecs;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una entidad que puede tener múltiples componentes.
 */
public class Entity {

    private String name;
    private List<Component> components;

    /**
     * Crea una nueva entidad con un nombre identificador.
     * @param name nombre de la entidad (por ejemplo, "Jugador" o "Enemigo").
     */
    public Entity(String name) {
        this.name = name;
        this.components = new ArrayList<>();
    }

    /**
     * Agrega un componente a la entidad.
     * @param component componente a agregar.
     */
    public void addComponent(Component component) {
        components.add(component);
    }

    /**
     * Obtiene el primer componente que coincida con el tipo indicado.
     * @param type clase del componente que se desea buscar.
     * @return componente encontrado o null si no existe.
     */
    public <T extends Component> T getComponent(Class<T> type) {
        for (Component c : components) {
            if (type.isInstance(c)) {
                return type.cast(c);
            }
        }
        return null;
    }

    /**
     * Ejecuta el update() de todos los componentes de la entidad.
     */
    public void update() {
        System.out.println("Actualizando entidad: " + name);
        for (Component c : components) {
            c.update();
        }
    }

    /**
     * Devuelve el nombre de la entidad.
     */
    public String getName() {
        return name;
    }
}
