import java.util.Random;

/*
 * Clase que representa un entrenador de Javalings que puede ser un NPC (entrenador normal) o un campeón. Gestiona un equipo de Javalings y toma decisiones para las batallas.
*/
public class Entrenador {
    private String nombre;
    private Javaling[] equipo;
    
    private int cantidadJavalings;
    private int javalingActivo;
    private boolean esCampeon;
    private static final Random random = new Random();
    
    /*
     * Constructor para un entrenador normal.
     * Parametro 1: string nombre: El nombre del entrenador
     * Parametro 2: int piso: El piso en el que se encuentra, determina la fuerza del equipo
    */
    public Entrenador(String nombre, int piso) {
        this.nombre = nombre;
        this.esCampeon = false;
        this.equipo = new Javaling[6];
        this.javalingActivo = 0;
        this.cantidadJavalings = 0;
        // Ahora que todas las variables están inicializadas, creamos el equipo
        generarEquipoAleatorioHelp(piso);
    }
    
    /*
     * Constructor para un entrenador campeón.
     * Parametro 1: int piso: El piso en el que se encuentra, determina la fuerza del equipo
    */
    public Entrenador(int piso) {
        this.nombre = "Campeón Javaling";
        this.esCampeon = true;
        this.equipo = new Javaling[6];
        this.javalingActivo = 0;
        this.cantidadJavalings = 0;
        // Ahora que todas las variables están inicializadas, creamos el equipo
        generarEquipoAleatorioHelp(piso);
    }
    
    /*
     * Método privado que realiza la generación del equipo sin disparar "this-escape".
     * Parametro 1: int piso: El piso en el que se encuentra, determina la fuerza del equipo
    */
    private void generarEquipoAleatorioHelp(int piso) {
        int k;
        if (piso <= 20) k = 1;
        else if (piso <= 30) k = 2;
        else if (piso <= 40) k = 3;
        else if (piso <= 50) k = 4;
        else k = 5;
        int minJavalings = esCampeon ? k : Math.max(1, k);
        int maxJavalings = esCampeon ? 6 : Math.min(k + 1, 6);
        this.cantidadJavalings = minJavalings + random.nextInt(maxJavalings - minJavalings + 1);
        int nivelBase;
        if (piso <= 5) {
            nivelBase = 5;
        } else {
            nivelBase = (int)(1.3 * piso);
        }
        
        if (esCampeon) {
            nivelBase += 5;
        }
        
        for (int i = 0; i < cantidadJavalings; i++) {
            if (esCampeon && i == 0) {
                equipo[i] = crearJavalingAleatorio(Tipo.DRAGON, nivelBase);
            } else {
                int probDragon = esCampeon ? 20 : 5;
                if (random.nextInt(100) < probDragon) {
                    equipo[i] = crearJavalingAleatorio(Tipo.DRAGON, nivelBase);
                } else {
                    equipo[i] = crearJavalingAleatorio(null, nivelBase);
                }
            }
            
            if (esCampeon) {
                asegurarAtaqueFuerte(equipo[i]);
            }
        }        
        this.javalingActivo = 0;
    }
    
    /*
     * Método público para generar un equipo aleatorio. Se mantiene por compatibilidad con el código existente.
     * Parametro 1: int piso: El piso en el que se encuentra, determina la fuerza del equipo
    */
    public void generarEquipoAleatorio(int piso) {
        generarEquipoAleatorioHelp(piso);
    }
    
    /*
     * Crea un Javaling aleatorio del tipo especificado y nivel.
     * Parametro 1: Tipo tipoForzado: El tipo de Javaling a crear (puede ser null para aleatorio)
     * Parametro 2: int nivelBase: El nivel base del Javaling
     * Return: Un nuevo Javaling aleatorio del tipo y nivel especificados
    */
    private Javaling crearJavalingAleatorio(Tipo tipoForzado, int nivelBase) {
        int nivel = nivelBase + random.nextInt(7) - 3;
        nivel = Math.max(1, nivel);
        String[] nombres = {"Spark", "Fluff", "Bolt", "Wave", "Flame", "Leaf", "Fang", "Storm", "Shadow", "Puff", "Blaze", "Aqua", "Terra", "Sky", "Star", "Moon"};
        String nombre = nombres[random.nextInt(nombres.length)] + "-" + random.nextInt(100);
        Tipo tipo;
        if (tipoForzado != null) {
            tipo = tipoForzado;
        } else {
            int rand = random.nextInt(100);
            if (rand < 33) {
                tipo = Tipo.AGUA;
            } else if (rand < 66) {
                tipo = Tipo.FUEGO;
            } else if (rand < 97) {
                tipo = Tipo.PLANTA;
            } else {
                tipo = Tipo.DRAGON;
            }
        }
        
        switch (tipo) {
            case AGUA:
                return Agua.crear(nombre, nivel);
            case FUEGO:
                return Fuego.crear(nombre, nivel);
            case PLANTA:
                return Planta.crear(nombre, nivel);
            case DRAGON:
                return Dragon.crear(nombre, nivel);
            default:
                return Agua.crear(nombre, nivel);
        }
    }
    
    /*
     * Asegura que un Javaling tenga al menos un ataque fuerte (potencia ≥ 100). Se utiliza principalmente para los Javalings del campeón.
     * Parametro 1: Javaling javaling: El Javaling al que asegurar un ataque fuerte
    */
    private void asegurarAtaqueFuerte(Javaling javaling) {
        boolean tieneAtaqueFuerte = false;
        
        for (int i = 0; i < 4; i++) {
            Movimiento mov = javaling.getMovimiento(i);
            if (mov != null && mov.getPotencia() >= 100) {
                tieneAtaqueFuerte = true;
                break;
            }
        }
        
        if (!tieneAtaqueFuerte) {
            int indiceReemplazar = 0;
            for (int i = 0; i < 4; i++) {
                if (javaling.getMovimiento(i) != null) {
                    indiceReemplazar = i;
                    break;
                }
            }
            
            Movimiento movFuerte = new Movimiento("Ataque Campeón", 100 + random.nextInt(21), 90 + random.nextInt(11), javaling.getTipo());            
            javaling.reemplazarMovimiento(indiceReemplazar, movFuerte);
        }
    }
    
    /*
     * Devuelve el Javaling activo para la batalla.
     * Return: El Javaling actualmente activo
    */
    public Javaling elegirJavalingActivo() {
        return equipo[javalingActivo];
    }
    
    /*
     * Selecciona el siguiente Javaling no derrotado como activo.
     * Return: true si se pudo seleccionar un Javaling, false si todos están derrotados
    */
    public boolean seleccionarSiguienteJavalingActivo() {
        for (int i = 0; i < cantidadJavalings; i++) {
            if (!equipo[i].estaDerrotado()) {
                javalingActivo = i;
                return true;
            }
        }
        return false;
    }
    
    /*
     * Decide qué movimiento usar contra un objetivo.
     * Parametro 1: Javaling objetivo: El Javaling objetivo contra el que se usará el movimiento
     * Return: El índice del mejor movimiento a usar
    */
    public int decidirMovimiento(Javaling objetivo) {
        Javaling activo = equipo[javalingActivo];
        Movimiento[] movimientos = activo.getMovimientos();
        
        int mejorIndice = 0;
        double mejorEfectividad = 0;
        
        for (int i = 0; i < movimientos.length; i++) {
            if (movimientos[i] != null) {
                if (movimientos[i].esEstado() && activo.getHpActual() < activo.getHpTotal() * 0.3) {
                    if (movimientos[i].getEfectoEstado().equals("curar")) {
                        return i;
                    }
                }
                
                if (!movimientos[i].esEstado()) {
                    double stab = (movimientos[i].getTipo() == activo.getTipo()) ? 1.5 : 1.0;
                    double efectividad = movimientos[i].getTipo().efectividadContra(objetivo.getTipo());
                    double valor = movimientos[i].getPotencia() * stab * efectividad;
                    
                    if (valor > mejorEfectividad) {
                        mejorEfectividad = valor;
                        mejorIndice = i;
                    }
                }
            }
        }        
        return mejorIndice;
    }
    
    /*
     * Comprueba si todos los Javalings del equipo están derrotados.
     * Return: true si todos los Javalings están derrotados, false en caso contrario
    */
    public boolean todosDerrotados() {
        for (int i = 0; i < cantidadJavalings; i++) {
            if (!equipo[i].estaDerrotado()) {
                return false;
            }
        }
        return true;
    }
      
    /*
     * Obtiene el nombre del entrenador.
     * Return: El nombre del entrenador
    */
    public String getNombre() {
        return nombre;
    }
    
    /*
     * Obtiene el equipo de Javalings del entrenador.
     * Return: Array con los Javalings del equipo
    */
    public Javaling[] getEquipo() {
        return equipo;
    }
    
    /*
     * Obtiene la cantidad de Javalings en el equipo.
     * Return: La cantidad de Javalings en el equipo
    */
    public int getCantidadJavalings() {
        return cantidadJavalings;
    }
    
    /*
     * Obtiene el índice del Javaling activo en el equipo.
     * Return: El índice del Javaling activo
    */
    public int getJavalingActivo() {
        return javalingActivo;
    }
    
    /*
     * Comprueba si el entrenador es un campeón.
     * Return: true si el entrenador es un campeón, false en caso contrario
    */
    public boolean esCampeon() {
        return esCampeon;
    }
}