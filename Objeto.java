import java.util.Random;
/*
 * Clase que representa un objeto que puede ser usado por el jugador.
   Los objetos pueden ser curativos, revivir o caramelos para subir de nivel.
 */
public class Objeto {
    private String nombre;
    private String tipo; 
    private int potencia;
    private boolean revive;
    private boolean esCurativo;
    private int cantidad;
    
    private static final Random random = new Random();
    
    /*
     * Constructor para crear un objeto.
     * Parametro 1: String nombre: El nombre del objeto
     * Parametro 2: String tipo: El tipo del objeto (curativo o caramelo)
     * Parametro 3: int potencia: La potencia o efecto del objeto
     * Parametro 4: boolean revive: Si el objeto puede revivir Javalings derrotados
    */
    public Objeto(String nombre, String tipo, int potencia, boolean revive) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.potencia = potencia;
        this.revive = revive;
        this.esCurativo = tipo.equals("curativo");
        this.cantidad = 1;
    }
    
    /*
     * Usa el objeto en un Javaling específico.
     * Parametro 1: Javaling javaling: El Javaling en el que se usará el objeto
     * Return: Mensaje describiendo el resultado de usar el objeto
    */
    public String usar(Javaling javaling) {
        if (tipo.equals("curativo")) {
            if (revive && javaling.estaDerrotado()) {
                javaling.curarCompleto();
                return nombre + " revivió a " + javaling.getNombre() + " y recuperó toda su salud!";
            } 
            else if (!revive && !javaling.estaDerrotado()) {
                int hpAnterior = javaling.getHpActual();
                int curacion = (int)(javaling.getHpTotal() * (potencia / 100.0));
                int hpNuevo = Math.min(javaling.getHpTotal(), hpAnterior + curacion);
                javaling.recibirDaño(hpAnterior - hpNuevo);
                return nombre + " curó a " + javaling.getNombre() + " en " + (hpNuevo - hpAnterior) + " puntos de salud!";
            }
            return "No se puede usar " + nombre + " en " + javaling.getNombre();
        }
        return "Este objeto no se puede usar en un solo Javaling.";
    }
    
    /*
     * Usa el objeto en todo el equipo de Javalings.
     * Parametro 1: Javaling[] javalings: Array con los Javalings del equipo
     * Return: Mensaje describiendo el resultado de usar el objeto
    */
    public String usarEnEquipo(Javaling[] javalings) {
        if (!tipo.equals("caramelo")) {
            return "Este objeto debe usarse en un solo Javaling.";
        }
        
        StringBuilder resultado = new StringBuilder(nombre + " usado en el equipo:\n");
        for (Javaling javaling : javalings) {
            if (javaling != null && !javaling.estaDerrotado()) {
                int nivelAnterior = javaling.getNivel();
                javaling.subirNivel(potencia);
                resultado.append(javaling.getNombre())
                         .append(" subió del nivel ")
                         .append(nivelAnterior)
                         .append(" al ")
                         .append(javaling.getNivel())
                         .append("!\n");
            }
        }
        return resultado.toString();
    }
    
    /*
     * Genera un objeto aleatorio.
     * Return: Un nuevo objeto aleatorio
    */
    public static Objeto generarObjetoAleatorio() {
        int rand = random.nextInt(100);
        
        if (rand < 20) {
            return new Objeto("Poción", "curativo", 20, false);
        } else if (rand < 50) {
            return new Objeto("Superpoción", "curativo", 50, false);
        } else if (rand < 60) {
            return new Objeto("Poción máxima", "curativo", 100, false);
        } else if (rand < 70) {
            return new Objeto("Revivir máximo", "curativo", 100, true);
        } else if (rand < 90) {
            return new Objeto("Caramelo pequeño", "caramelo", 1, false);
        } else {
            return new Objeto("Caramelo grande", "caramelo", 2, false);
        }
    }
    /*
     * Obtiene el nombre del objeto.
     * Return: El nombre del objeto
    */
    public String getNombre() {
        return nombre;
    }
    
    /*
     * Obtiene el tipo del objeto.
     * Return: El tipo del objeto
    */
    public String getTipo() {
        return tipo;
    }
    
    /*
     * Obtiene la potencia del objeto.
     * Return: La potencia o efecto del objeto
    */
    public int getPotencia() {
        return potencia;
    }
    
    /*
     * Comprueba si el objeto puede revivir Javalings.
     * Return: true si el objeto puede revivir, false en caso contrario
    */
    public boolean esRevive() {
        return revive;
    }
    
    /*
     * Comprueba si el objeto es curativo.
     * Return: true si el objeto es curativo, false en caso contrario
    */
    public boolean getEsCurativo() {
        return esCurativo;
    }
    
    /*
     * Obtiene la cantidad del objeto.
     * Return: La cantidad del objeto
    */
    public int getCantidad() {
        return cantidad;
    }
    
    /*
     * Establece la cantidad del objeto.
     * Parametro 1: int cantidad: La nueva cantidad del objeto
    */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    /*
     * Devuelve una representación en texto del objeto.
     * Return: String con la información del objeto
    */
    @Override
    public String toString() {
        if (tipo.equals("curativo")) {
            if (revive) {
                return nombre + " (Revive y cura 100%)";
            } else {
                return nombre + " (Cura " + potencia + "%)";
            }
        } else {
            return nombre + " (+" + potencia + " nivel" + (potencia > 1 ? "es" : "") + ")";
        }
    }
}
