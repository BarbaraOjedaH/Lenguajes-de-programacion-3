/*
 * Clase que representa un Javaling de tipo Agua.
   Posee una habilidad especial llamada "Oleaje" que aumenta el daño cuando recibe daño en el turno anterior.
*/
public class Agua extends Javaling {
    
    private boolean oleaje;    
    private boolean recibidoDañoAnterior;

    /*
     * Constructor privado para crear un Javaling de tipo Agua.
     * Parametro 1: string nombre: El nombre del Javaling
     * Parametro 2: int nivel El nivel inicial del Javaling
    */
    private Agua(String nombre, int nivel) {
        super(nombre, 55, nivel);
        this.setTipo(Tipo.AGUA);
        this.oleaje = false;
        this.recibidoDañoAnterior = false;
    }
    
    /*
     * Método estático para crear una instancia de Agua.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
     * Return: Una nueva instancia de Agua inicializada correctamente
    */
    public static Agua crear(String nombre, int nivel) {
        return crearJavaling(new Agua(nombre, nivel));
    }
    
    /*
     * Calcula el factor de habilidad que se aplica al daño.
     * Return: 1.15 si el oleaje está activo, 1.0 en caso contrario
    */
    @Override
    protected double calcularFactorHabilidad() {
        return oleaje ? 1.15 : 1.0;
    }
    
    /*
     * Recibe daño y registra si se recibió daño en este turno.
     * Parametro 1: int daño: La cantidad de daño a recibir
     * Return: true si el Javaling sigue con vida, false si está derrotado
    */
    @Override
    public boolean recibirDaño(int daño) {
        if (daño > 0) {
            recibidoDañoAnterior = true;
        }
        return super.recibirDaño(daño);
    }
    
    /*
     * Activa el efecto especial del Javaling de tipo Agua.
     * Activa oleaje si recibió daño en el turno anterior.
    */
    @Override
    public void activarEfectoEspecial() {
        oleaje = recibidoDañoAnterior;
        recibidoDañoAnterior = false;
    }
    
    /*
     * Devuelve una representación en texto del Javaling de tipo Agua.
     * Return: String con la información del Javaling y estado del oleaje
    */
    @Override
    public String toString() {
        return super.toString() + (oleaje ? " [Oleaje Activo]" : "");
    }
}