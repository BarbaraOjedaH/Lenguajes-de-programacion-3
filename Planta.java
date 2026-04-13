/*
 * Clase que representa un Javaling de tipo Planta.
   Posee una habilidad especial llamada "Fotosíntesis" que recupera 5% de la vida total cada turno.
*/
public class Planta extends Javaling {
    private int fotosintesis;
    
    /*
     * Constructor privado para crear un Javaling de tipo Planta.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
    */
    private Planta(String nombre, int nivel) {
        super(nombre, 65, nivel); 
        this.setTipo(Tipo.PLANTA);
        this.fotosintesis = 0;
    }
    
    /*
     * Método estático para crear una instancia de Planta.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
     * Return: Una nueva instancia de Planta inicializada correctamente
    */
    public static Planta crear(String nombre, int nivel) {
        return crearJavaling(new Planta(nombre, nivel));
    }
    
    /*
     * Calcula el factor de habilidad que se aplica al daño.
     * Return: 1.0 como valor base para el tipo Planta
    */
    @Override
    protected double calcularFactorHabilidad() {
        return 1.0;
    }
    
    /*
     * Activa el efecto especial del Javaling de tipo Planta.
     * Recupera 5% de la vida total si no está a máxima salud.
    */
    @Override
    public void activarEfectoEspecial() {
        int curacion = (int)(getHpTotal() * 0.05);
        if (curacion > 0 && getHpActual() < getHpTotal()) {
            setHpActual(Math.min(getHpTotal(), getHpActual() + curacion));
            fotosintesis++; 
        }
    }
    
    /*
     * Devuelve una representación en texto del Javaling de tipo Planta.
     * Return: String con la información del Javaling y contador de fotosíntesis
    */
    @Override
    public String toString() {
        return super.toString() + " [Fotosíntesis: " + fotosintesis + "]";
    }
}