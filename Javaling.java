import java.util.Random;
/*
 * Clase abstracta base para todos los tipos de Javaling.
   Define las propiedades y comportamientos comunes a todos los Javalings.
*/
public abstract class Javaling {
    private String nombre;
    protected int hpBase;
    private int hpTotal;
    private int hpActual;
    protected int velocidad;
    private Tipo tipo;
    private Movimiento[] movimientos;
    private int nivel;
    private static final Random random = new Random();
    
    /*
     * Constructor para crear un Javaling base.
     * Parametro 1: String nombre: El nombre del Javaling
     * Parametro 2: int hpBase: Los puntos de vida base del Javaling
     * Parametro 3: int nivel: El nivel inicial del Javaling
    */
    public Javaling(String nombre, int hpBase, int nivel) {
        this.nombre = nombre;
        this.hpBase = hpBase + random.nextInt(11) - 5;
        this.nivel = nivel;
        this.velocidad = 200 + random.nextInt(200);
        this.movimientos = new Movimiento[4];        
        this.hpTotal = ((2 * this.hpBase * this.nivel) / 100) + this.nivel + 10;
        this.hpActual = this.hpTotal;
    }
    
    /*
     * Método estático para crear una instancia de subclase.
     * Parametro 1: T javaling: La instancia de Javaling a inicializar
     * Return: La instancia de Javaling inicializada
    */
    protected static <T extends Javaling> T crearJavaling(T javaling) {
        javaling.inicializarMovimientos();
        return javaling;
    }
    
    /*
     * Calcula los puntos de vida totales basados en el HP base y nivel.
    */
    protected void calcularHPTotal() {
        this.hpTotal = ((2 * this.hpBase * this.nivel) / 100) + this.nivel + 10;
    }
    
    /*
     * Inicializa los movimientos del Javaling de forma aleatoria.
    */
    protected void inicializarMovimientos() {
        if (tipo != null) {
            movimientos[0] = Movimiento.generarMovimientoAleatorio(tipo);
            movimientos[1] = Movimiento.generarMovimientoAleatorio(tipo);
        } else {
            movimientos[0] = Movimiento.generarMovimientoAleatorio(Tipo.AGUA);
            movimientos[1] = Movimiento.generarMovimientoAleatorio(Tipo.AGUA);
        }
        movimientos[2] = Movimiento.generarMovimientoEstado();
        
        if (random.nextBoolean()) {
            try {
                Tipo[] tipos = Tipo.values();
                if (tipos != null && tipos.length > 0) {
                    Tipo tipoAleatorio = tipos[random.nextInt(tipos.length)];
                    movimientos[3] = Movimiento.generarMovimientoAleatorio(tipoAleatorio);
                }
            } catch (Exception e) {
            }
        }
    }
    
    /*
     * Comprueba si se debe añadir un cuarto movimiento basado en el nivel.
     * Parametro 1: int nivelInicial: El nivel inicial de referencia
    */
    public void comprobarCuartoMovimiento(int nivelInicial) {
        if (movimientos[3] == null && nivel >= nivelInicial + 7) {
            try {
                Tipo[] tipos = Tipo.values();
                if (tipos != null && tipos.length > 0) {
                    Tipo tipoAleatorio = tipos[random.nextInt(tipos.length)];
                    movimientos[3] = Movimiento.generarMovimientoAleatorio(tipoAleatorio);
                }
            } catch (Exception e) {
            }
        }
    }
    
    /*
     * Ataca a un Javaling objetivo con el movimiento especificado.
     * Parametro 1: Javaling objetivo: El Javaling objetivo del ataque
     * Parametro 2: int indiceMov: El índice del movimiento a utilizar
     * Return: La cantidad de daño realizado
    */
    public int atacar(Javaling objetivo, int indiceMov) {
        if (indiceMov < 0 || indiceMov >= movimientos.length || movimientos[indiceMov] == null) {
            return 0;
        }
        
        Movimiento mov = movimientos[indiceMov];
        
        if (mov.esEstado()) {
            aplicarEfectoEstado(mov.getEfectoEstado());
            return 0;
        }
        
        if (!mov.acierta()) {
            return 0;
        }
        
        double stab = (mov.getTipo() == this.tipo) ? 1.5 : 1.0;        
        double efectividad = mov.getTipo().efectividadContra(objetivo.getTipo());        
        double habilidad = calcularFactorHabilidad();        
        int baseDamage = ((2 * nivel + 2) * mov.getPotencia() * hpBase) / 100;
        int damage = (int) Math.round((baseDamage / 50.0 + 2) * stab * efectividad * habilidad);
        objetivo.recibirDaño(damage);        
        return damage;
    }
    
    /*
     * Calcula el factor de habilidad que se aplica al daño.
     * Return: El factor de habilidad específico del tipo de Javaling
    */
    protected abstract double calcularFactorHabilidad();
    
    /*
     * Recibe daño y reduce los puntos de vida actuales.
     * Parametro 1: int daño: La cantidad de daño a recibir
     * Return: true si el Javaling sigue con vida, false si está derrotado
    */
    public boolean recibirDaño(int daño) {
        this.hpActual = Math.max(0, this.hpActual - daño);
        return this.hpActual > 0;
    }
    
    /*
     * Aplica un efecto de estado al Javaling.
     * Parametro 1: String efecto: El tipo de efecto a aplicar
    */
    protected void aplicarEfectoEstado(String efecto) {
        switch (efecto) {
            case "curar":
                this.hpActual = Math.min(this.hpTotal, this.hpActual + (int)(this.hpTotal * 0.2));
                break;
            case "aumentar defensa":
                break;
            case "aumentar velocidad":
                this.velocidad = (int)(this.velocidad * 1.1);
                break;
            case "aumentar ataque":
                break;
            default:
                break;
        }
    }
    
    /*
     * Cura completamente al Javaling restaurando todos sus HP.
    */
    public void curarCompleto() {
        this.hpActual = this.hpTotal;
    }
    
    /*
     * Aumenta el nivel del Javaling y recalcula sus estadísticas.
     * Parametro 1: int niveles: La cantidad de niveles a aumentar
    */
    public void subirNivel(int niveles) {
        for (int i = 0; i < niveles; i++) {
            this.nivel++;
            calcularHPTotal();
        }
    }
    
    /*
     * Activa el efecto especial específico del tipo de Javaling.
    */
    public abstract void activarEfectoEspecial();
    
    /*
     * Comprueba si el Javaling está derrotado (HP igual a 0).
     * Return: true si el Javaling está derrotado, false en caso contrario
    */
    public boolean estaDerrotado() {
        return hpActual <= 0;
    }
    
     /*
     * Obtiene el nombre del Javaling.
     * Return: El nombre del Javaling
    */
    public String getNombre() {
        return nombre;
    }
    
    /*
     * Establece el nombre del Javaling.
     * Parametro 1: String nombre: El nuevo nombre del Javaling
    */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /*
     * Obtiene los puntos de vida base del Javaling.
     * Return: Los puntos de vida base
    */
    public int getHpBase() {
        return hpBase;
    }
    
    /*
     * Obtiene los puntos de vida totales del Javaling.
     * Return: Los puntos de vida totales
    */
    public int getHpTotal() {
        return hpTotal;
    }
    
    /*
     * Obtiene los puntos de vida actuales del Javaling.
     * Return: Los puntos de vida actuales
    */
    public int getHpActual() {
        return hpActual;
    }
    
    /*
     * Obtiene la velocidad del Javaling.
     * Return: La velocidad del Javaling
    */
    public int getVelocidad() {
        return velocidad;
    }
    
    /*
     * Obtiene el nivel del Javaling.
     * Return: El nivel del Javaling
    */
    public int getNivel() {
        return nivel;
    }
    
    /*
     * Obtiene el tipo del Javaling.
     * Return: El tipo del Javaling
    */
    public Tipo getTipo() {
        return tipo;
    }
    
    /*
     * Obtiene todos los movimientos del Javaling.
     * Return: Array con los movimientos del Javaling
    */
    public Movimiento[] getMovimientos() {
        return movimientos;
    }
    
    /*
     * Obtiene un movimiento específico del Javaling.
     * Parametro 1: int indice: El índice del movimiento a obtener
     * Return: El movimiento en el índice especificado, o null si no existe
    */
    public Movimiento getMovimiento(int indice) {
        if (indice >= 0 && indice < movimientos.length) {
            return movimientos[indice];
        }
        return null;
    }
    
    /*
     * Reemplaza un movimiento del Javaling por uno nuevo.
     * Parametro 1: int indice: El índice del movimiento a reemplazar
     * Parametro 2: Movimiento nuevoMovimiento: El nuevo movimiento
     * Return: true si se reemplazó correctamente, false en caso contrario
    */
    public boolean reemplazarMovimiento(int indice, Movimiento nuevoMovimiento) {
        if (indice >= 0 && indice < movimientos.length) {
            movimientos[indice] = nuevoMovimiento;
            return true;
        }
        return false;
    }
    
    /*
     * Establece el tipo del Javaling.
     * Parametro 1: Tipo tipo: El nuevo tipo del Javaling
    */
    protected void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    
    /*
     * Establece los puntos de vida actuales del Javaling.
     * Parametro 1: int hp: Los nuevos puntos de vida actuales
    */
    protected void setHpActual(int hp) {
        this.hpActual = hp;
    }
    
    /*
     * Establece los puntos de vida totales del Javaling.
     * Parametro 1: int hp: Los nuevos puntos de vida totales
    */
    protected void setHpTotal(int hp) {
        this.hpTotal = hp;
    }
    
    /*
     * Devuelve una representación en texto del Javaling.
     * Return: String con la información básica del Javaling
    */
    @Override
    public String toString() {
        return nombre + " (Nivel " + nivel + ") [" + tipo + "] " + 
               "HP: " + hpActual + "/" + hpTotal + 
               ", Velocidad: " + velocidad;
    }
}