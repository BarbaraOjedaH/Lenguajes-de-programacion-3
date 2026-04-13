/*
 * Clase que representa un Javaling de tipo Dragón.
   Posee una habilidad especial llamada "Multiescamas" que reduce el daño recibido al 10% la primera vez que es atacado.
*/
public class Dragon extends Javaling {
    private boolean multiescamas;
    
    /*
     * Constructor privado para crear un Javaling de tipo Dragón.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
    */
    private Dragon(String nombre, int nivel) {
        super(nombre, 70, nivel);
        this.setTipo(Tipo.DRAGON);
        this.multiescamas = true;
    }
    
    /*
     * Método estático para crear una instancia de Dragon.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
     * Return: Una nueva instancia de Dragon inicializada correctamente
    */
    public static Dragon crear(String nombre, int nivel) {
        return crearJavaling(new Dragon(nombre, nivel));
    }
    
    /*
     * Calcula el factor de habilidad que se aplica al daño.
     * Return: 1.0 como valor base para el tipo Dragon
    */
    @Override
    protected double calcularFactorHabilidad() {
        return 1.0;
    }
    
    /*
     * Recibe daño y aplica la habilidad Multiescamas si está activa, reduciendo el daño al 10% y desactivando la habilidad.
     * Parametro 1: int daño: La cantidad de daño a recibir
     * Return: true si el Javaling sigue con vida, false si está derrotado
    */
    @Override
    public boolean recibirDaño(int daño) {
        if (multiescamas) {
            daño = (int)(daño * 0.1);
            multiescamas = false;
        }
        return super.recibirDaño(daño);
    }
    
    /*
     * Activa el efecto especial del Javaling de tipo Dragón. Reactiva Multiescamas si tiene la salud completa.
    */
    @Override
    public void activarEfectoEspecial() {
        if (getHpActual() == getHpTotal()) {
            multiescamas = true;
        }
    }
    
    /*
     * Cura completamente al Javaling y restaura Multiescamas.
    */
    @Override
    public void curarCompleto() {
        super.curarCompleto();
        multiescamas = true;
    }
    
    /*
     * Devuelve una representación en texto del Javaling de tipo Dragón.
     * Return: String con la información del Javaling y estado de Multiescamas
    */
    @Override
    public String toString() {
        return super.toString() + (multiescamas ? " [Multiescamas Activo]" : "");
    }
}