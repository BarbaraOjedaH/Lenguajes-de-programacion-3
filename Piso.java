import java.util.Random;
/*
 * Clase que representa un piso en el juego.
   Gestiona los encuentros, batallas y recompensas en cada piso.
*/
public class Piso {
    public int numPiso;
    private String[] opcionesPiso;
    private boolean esCentroSansanito;
    private static final Random random = new Random();
    
    /*
     * Constructor para crear un nuevo piso.
     * Parametro 1: int numPiso: El número del piso
    */
    public Piso(int numPiso) {
        this.numPiso = numPiso;
        this.esCentroSansanito = (numPiso % 10 == 0);

        if (!esCentroSansanito) {
            opcionesPiso = new String[]{"Pelear", "Capturar", "Objeto"};
        } else {
            opcionesPiso = new String[]{"Curar"};
        }
    }
    
    /*
     * Determina si hay un encuentro con el campeón en este piso.
     * Return: true si hay un encuentro con el campeón, false en caso contrario
    */
    public boolean encontrarCampeon() {
        if (numPiso < 30) {
            return false;
        }
        
        int probabilidad = 5 + (numPiso - 30);
        return random.nextInt(100) < probabilidad;
    }
    
    /*
     * Crea un entrenador para batalla en este piso.
     * Parametro 1: boolean esCampeon: Si el entrenador a crear es el campeón
     * Return: Un nuevo entrenador
    */
    public Entrenador crearEntrenador(boolean esCampeon) {
        if (esCampeon) {
            return new Entrenador(numPiso);
        } else {
            String[] nombresEntrenador = {"Ash", "Misty", "Brock", "Gary", "Lance", "Cynthia", "Blue", "Red", "Silver", "Gold", "May", "Dawn", "Iris"};
            String nombre = nombresEntrenador[random.nextInt(nombresEntrenador.length)];
            return new Entrenador(nombre, numPiso);
        }
    }
    
    /*
     * Cura a todos los Javalings del jugador.
     * Parametro 1: Jugador jugador: El jugador cuyos Javalings serán curados
    */
    public void curar(Jugador jugador) {
        jugador.curarEquipo();
    }
    
    /*
     * Ejecuta la decisión correspondiente al piso actual.
     * Parametro 1: Jugador jugador: El jugador que ejecuta la decisión
    */
    public void ejecutarDecisión(Jugador jugador) {
        if (esCentroSansanito) {
            curar(jugador);
        }
    }
    
    /*
     * Crea un Javaling salvaje para encuentros en este piso.
     * Return: Un nuevo Javaling salvaje
    */
    public Javaling crearJavalingSalvaje() {
        int nivelBase;
        if (numPiso <= 5) {
            nivelBase = 5;
        } else {
            nivelBase = (int)(1.3 * numPiso);
        }
        int nivel = nivelBase + random.nextInt(7) - 3;
        nivel = Math.max(1, nivel);
        
        String[] nombres = {"Wild", "Feral", "Savage", "Untamed", "Free"};
        String nombre = nombres[random.nextInt(nombres.length)] + "-" + random.nextInt(100);
        
        int rand = random.nextInt(100);
        if (rand < 33) {
            return Agua.crear(nombre, nivel);
        } else if (rand < 66) {
            return Fuego.crear(nombre, nivel);
        } else if (rand < 97) {
            return Planta.crear(nombre, nivel);
        } else { 
            return Dragon.crear(nombre, nivel);
        }
    }
    
    /*
     * Crea un objeto aleatorio para encuentros en este piso.
     * Return: Un nuevo objeto aleatorio
    */
    public Objeto crearObjetoAleatorio() {
        return Objeto.generarObjetoAleatorio();
    }
    
    /*
     * Procesa las acciones que ocurren en un Centro Sansanito.
     * Parametro 1: Jugador jugador: El jugador que visita el Centro Sansanito
     * Return: Mensaje describiendo lo que ocurrió en el Centro Sansanito
    */
    public String procesarCentroSansanito(Jugador jugador) {
        jugador.curarEquipo();
        
        Objeto objeto1 = Objeto.generarObjetoAleatorio();
        Objeto objeto2 = Objeto.generarObjetoAleatorio();
        jugador.añadirObjeto(objeto1);
        jugador.añadirObjeto(objeto2);
        
        return "¡Bienvenido al Centro Sansanito!\n" + 
               "Todos tus Javalings han sido curados.\n" +
               "Has recibido: " + objeto1.getNombre() + " y " + objeto2.getNombre() + ".";
    }
    
    /*
     * Obtiene el número del piso.
     * Return: El número del piso
    */
    public int getNumeroPiso() {
        return numPiso;
    }

    /*
     * Obtiene las opciones disponibles en este piso.
     * Return: Array con las opciones disponibles
    */
    public String[] getOpcionesPiso() {
        return opcionesPiso;
    }
    
    /*
     * Comprueba si este piso es un Centro Sansanito.
     * Return: true si es un Centro Sansanito, false en caso contrario
    */
    public boolean esCentroSansanito() {
        return esCentroSansanito;
    }
}