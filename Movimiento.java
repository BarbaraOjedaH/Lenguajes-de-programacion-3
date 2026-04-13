import java.util.Random;
/*
 * Clase que representa un movimiento o ataque que puede realizar un Javaling.
   Puede ser un movimiento de ataque o un movimiento de estado.
*/
public class Movimiento {
    private String nombre;
    private int potencia;
    private int precision;
    private Tipo tipo;
    private boolean esEstado;
    private String efectoEstado;
    
    private static final Random random = new Random();
    
    /*
     * Constructor para un movimiento de ataque.
     * Parametro 1: String nombre: El nombre del movimiento
     * Parametro 2: int potencia: La potencia o daño base del movimiento
     * Parametro 3: int precision: La precisión del movimiento (0-100)
     * Parametro 4: Tipo tipo: El tipo elemental del movimiento
    */
    public Movimiento(String nombre, int potencia, int precision, Tipo tipo) {
        this.nombre = nombre;
        this.potencia = Math.min(120, Math.max(0, potencia)); 
        this.precision = Math.min(100, Math.max(0, precision));
        this.tipo = tipo;
        this.esEstado = false;
        this.efectoEstado = null;
    }
    
    /*
     * Constructor para un movimiento de estado.
     * Parametro 1: String nombre: El nombre del movimiento
     * Parametro 2: int precision: La precisión del movimiento (0-100)
     * Parametro 3: Tipo tipo: El tipo elemental del movimiento
     * Parametro 4: String efectoEstado: El efecto de estado que aplica el movimiento
    */
    public Movimiento(String nombre, int precision, Tipo tipo, String efectoEstado) {
        this.nombre = nombre;
        this.potencia = 0;
        this.precision = Math.min(100, Math.max(0, precision));
        this.tipo = tipo;
        this.esEstado = true;
        this.efectoEstado = efectoEstado;
    }
    
    /*
     * Determina si el movimiento acierta basado en su precisión.
     * Return: true si el movimiento acierta, false si falla
    */
    public boolean acierta() {
        return random.nextInt(100) < precision;
    }
    
    /*
     * Obtiene el nombre del movimiento.
     * Return: El nombre del movimiento
    */
    public String getNombre() {
        return nombre;
    }
    
    /*
     * Obtiene la potencia del movimiento.
     * Return: La potencia del movimiento
    */
    public int getPotencia() {
        return potencia;
    }
    
    /*
     * Obtiene la precisión del movimiento.
     * Return: La precisión del movimiento
    */
    public int getPrecision() {
        return precision;
    }
    
    /*
     * Obtiene el tipo del movimiento.
     * Return: El tipo del movimiento
    */
    public Tipo getTipo() {
        return tipo;
    }
    
    /*
     * Determina si el movimiento es de estado.
     * Return: true si es un movimiento de estado, false si es de ataque
    */
    public boolean esEstado() {
        return esEstado;
    }
    
    /*
     * Obtiene el efecto de estado del movimiento.
     * Return: El efecto de estado, o null si no es un movimiento de estado
    */
    public String getEfectoEstado() {
        return efectoEstado;
    }
    
    /*
     * Devuelve una representación en texto del movimiento.
     * Return: String con la información del movimiento
    */
    @Override
    public String toString() {
        String tipoStr = esEstado ? "Estado" : "Ataque";
        return nombre + " [" + tipoStr + " - " + tipo + "] " + 
               (esEstado ? "Efecto: " + efectoEstado : "Potencia: " + potencia) + 
               " (Precisión: " + precision + "%)";
    }
    
    /*
     * Genera un movimiento aleatorio del tipo especificado.
     * Parametro 1: Tipo tipo: El tipo del movimiento a generar
     * Return: Un nuevo movimiento aleatorio
    */
    public static Movimiento generarMovimientoAleatorio(Tipo tipo) {
        if (tipo == null) {
            return new Movimiento("Pistola Agua", 40, 90, Tipo.AGUA);
        }
        
        String[] nombresAgua = {"Pistola Agua", "Hidropulso", "Surf", "Cascada", "Hidrobomba"};
        String[] nombresFuego = {"Ascuas", "Lanzallamas", "Llamarada", "Rueda Fuego", "Nitrocarga"};
        String[] nombresPlanta = {"Látigo Cepa", "Hoja Afilada", "Rayo Solar", "Drenadoras", "Tormenta Floral"};
        String[] nombresDragon = {"Garra Dragón", "Pulso Dragón", "Cometa Draco", "Enfado", "Meteoro Draco"};
        
        String[] nombresEstado = {"Recuperación", "Fortaleza", "Protección", "Agilidad", "Danza"};
        String[] efectosEstado = {"curar", "aumentar defensa", "proteger", "aumentar velocidad", "aumentar ataque"};
        
        String[] nombresTipo;
        
        switch (tipo) {
            case AGUA:
                nombresTipo = nombresAgua;
                break;
            case FUEGO:
                nombresTipo = nombresFuego;
                break;
            case PLANTA:
                nombresTipo = nombresPlanta;
                break;
            case DRAGON:
                nombresTipo = nombresDragon;
                break;
            default:
                nombresTipo = nombresAgua;
        }
        
        if (random.nextInt(5) == 0) {
            String nombre = nombresEstado[random.nextInt(nombresEstado.length)];
            String efecto = efectosEstado[random.nextInt(efectosEstado.length)];
            return new Movimiento(nombre, 90 + random.nextInt(11), tipo, efecto);
        } else {
            String nombre = nombresTipo[random.nextInt(nombresTipo.length)];
            return new Movimiento(nombre, 40 + random.nextInt(81), 70 + random.nextInt(31), tipo);
        }
    }
    
    /*
     * Genera un movimiento de estado aleatorio.
     * Return: Un nuevo movimiento de estado aleatorio
    */
    public static Movimiento generarMovimientoEstado() {
        String[] nombresEstado = {"Recuperación", "Fortaleza", "Protección", "Agilidad", "Danza"};
        String[] efectosEstado = {"curar", "aumentar defensa", "proteger", "aumentar velocidad", "aumentar ataque"};
        
        Tipo[] tipos = Tipo.values();
        if (tipos == null || tipos.length == 0) {
            return new Movimiento("Recuperación", 95, Tipo.AGUA, "curar");
        }
        
        Tipo tipoAleatorio = tipos[random.nextInt(tipos.length)];
        
        String nombre = nombresEstado[random.nextInt(nombresEstado.length)];
        String efecto = efectosEstado[random.nextInt(efectosEstado.length)];
        
        return new Movimiento(nombre, 90 + random.nextInt(11), tipoAleatorio, efecto);
    }
}
