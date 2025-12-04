package co.edu.udistrtital.componentPattern.ecs;

/**
 * Interfaz base para todos los componentes del sistema.
 */
public interface Component {

    /**
     * Ejecuta la lógica del componente en cada "tick" del juego.
     */
    void update();

    /**
     * Devuelve la entidad padre a la que pertenece este componente.
     */
    Entity getParent();
}
