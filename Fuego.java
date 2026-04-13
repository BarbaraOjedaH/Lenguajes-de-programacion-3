/*
 * Clase que representa un Javaling de tipo Fuego.
   Posee una habilidad especial llamada "En Llamas" que aumenta el daño después de realizar tres ataques.
 */
public class Fuego extends Javaling {
    private int enLlamas;
    private boolean estadoEnLlamas;
    
    /*
     * Constructor privado para crear un Javaling de tipo Fuego.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
    */
    private Fuego(String nombre, int nivel) {
        super(nombre, 60, nivel);
        this.setTipo(Tipo.FUEGO);
        this.enLlamas = 0;
        this.estadoEnLlamas = false;
    }
    
    /*
     * Método estático para crear una instancia de Fuego.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int nivel: El nivel inicial del Javaling
     * Return: Una nueva instancia de Fuego inicializada correctamente
    */
    public static Fuego crear(String nombre, int nivel) {
        return crearJavaling(new Fuego(nombre, nivel));
    }
    
    /*
     * Calcula el factor de habilidad que se aplica al daño.
     * Return: 1.2 si está en llamas, 1.0 en caso contrario
    */
    @Override
    protected double calcularFactorHabilidad() {
        return estadoEnLlamas ? 1.2 : 1.0;
    }
    
    /*
     * Ataca a un objetivo con el movimiento especificado e incrementa el contador enLlamas si el movimiento tiene potencia.
     * Parametro 1: Javaling objetivo: El Javaling objetivo del ataque
     * Parametro 2: int indiceMov: El índice del movimiento a utilizar
     * Return: La cantidad de daño realizado
    */
    @Override
    public int atacar(Javaling objetivo, int indiceMov) {
        if (indiceMov >= 0 && indiceMov < getMovimientos().length && getMovimiento(indiceMov) != null) {
            if (getMovimiento(indiceMov).getPotencia() > 0) {
                enLlamas++;
                if (enLlamas >= 3) {
                    estadoEnLlamas = true;
                }
            }
        }
        return super.atacar(objetivo, indiceMov);
    }
    
    /*
     * Activa el efecto especial del Javaling de tipo Fuego.
       No tiene efecto adicional ya que el efecto se maneja en el método atacar.
    */
    @Override
    public void activarEfectoEspecial() {}
    
    /*
     * Cura completamente al Javaling y reinicia el contador y estado enLlamas.
    */
    @Override
    public void curarCompleto() {
        super.curarCompleto();
        enLlamas = 0;
        estadoEnLlamas = false;
    }
    
    /*
     * Devuelve una representación en texto del Javaling de tipo Fuego.
     * Return: String con la información del Javaling y estado enLlamas
    */
    @Override
    public String toString() {
        return super.toString() + (estadoEnLlamas ? " [En Llamas]" : " [Contador: " + enLlamas + "/3]");
    }
}