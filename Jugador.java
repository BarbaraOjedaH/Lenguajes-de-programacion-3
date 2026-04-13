import java.util.ArrayList;
import java.util.List;
/*
 * Clase que representa al jugador en el juego.
   Gestiona su equipo de Javalings, inventario de objetos y progresión por pisos.
*/
public class Jugador implements Batalla {
    private String nombre;
    private Javaling[] equipo;
    private List<Objeto> bolsa;
    private int javalingActivo;
    private Piso pisoActual;
    
    /*
     * Constructor para crear un nuevo jugador.
     * Parametro 1: String nombre: El nombre del jugador
     * Parametro 2: Javaling javalingInicial: El Javaling inicial del jugador
    */
    public Jugador(String nombre, Javaling javalingInicial) {
        this.nombre = nombre;
        this.equipo = new Javaling[6];
        this.equipo[0] = javalingInicial;
        this.javalingActivo = 0;
        this.bolsa = new ArrayList<>();
        this.pisoActual = new Piso(1);
    }
    
    /*
     * Devuelve el Javaling activo para la batalla.
     * Return: El Javaling actualmente activo
    */
    @Override
    public Javaling elegirJavalingActivo() {
        return equipo[javalingActivo];
    }
    
    /*
     * Cambia el Javaling activo por otro del equipo.
     * Parametro 1: int indice: El índice del Javaling al que cambiar
     * Return: true si se pudo cambiar, false si no (indice inválido o Javaling derrotado)
    */
    public boolean cambiarJavalingActivo(int indice) {
        if (indice >= 0 && indice < 6 && equipo[indice] != null && !equipo[indice].estaDerrotado()) {
            javalingActivo = indice;
            return true;
        }
        return false;
    }
    
    /*
     * Añade un nuevo Javaling al equipo en la primera posición disponible.
     * Parametro 1: Javaling javaling: El Javaling a añadir
     * Return: true si se pudo añadir, false si el equipo está lleno
    */
    public boolean añadirJavaling(Javaling javaling) {
        for (int i = 0; i < 6; i++) {
            if (equipo[i] == null) {
                equipo[i] = javaling;
                return true;
            }
        }
        return false;
    }
    
    /*
     * Reemplaza un Javaling del equipo por otro nuevo.
     * Parametro 1: int indice: El índice del Javaling a reemplazar
     * Parametro 2: Javaling nuevoJavaling: El nuevo Javaling que lo reemplazará
     * Return: true si se pudo reemplazar, false si no (indice inválido)
    */
    public boolean reemplazarJavaling(int indice, Javaling nuevoJavaling) {
        if (indice >= 0 && indice < 6 && equipo[indice] != null) {
            equipo[indice] = nuevoJavaling;
            return true;
        }
        return false;
    }
    
    /*
     * Añade un objeto a la bolsa del jugador.
     * Parametro 1: Objeto objeto: El objeto a añadir
    */
    public void añadirObjeto(Objeto objeto) {
        bolsa.add(objeto);
    }
    
    /*
     * Usa un objeto de la bolsa en el Javaling activo o en todo el equipo.
     * Parametro 1: Objeto item: El objeto a usar
    */
    public void usarObjeto(Objeto item) {
        if (item == null) return;
        
        int indiceObjeto = bolsa.indexOf(item);
        if (indiceObjeto < 0) return;
        
        if (item.getTipo().equals("caramelo")) {
            item.usarEnEquipo(equipo);
            bolsa.remove(indiceObjeto);
        } else {
            item.usar(equipo[javalingActivo]);
            bolsa.remove(indiceObjeto);
        }
    }
    
    /*
     * Usa un objeto de la bolsa en un Javaling específico o en todo el equipo.
     * Parametro 1: int indiceObjeto: El índice del objeto en la bolsa
     * Parametro 2: int indiceJavaling: El índice del Javaling en el equipo
     * Return: Mensaje describiendo el resultado de usar el objeto
    */
    public String usarObjeto(int indiceObjeto, int indiceJavaling) {
        if (indiceObjeto < 0 || indiceObjeto >= bolsa.size()) {
            return "Objeto inválido.";
        }
        
        Objeto objeto = bolsa.get(indiceObjeto);
        
        if (objeto.getTipo().equals("caramelo")) {
            String resultado = objeto.usarEnEquipo(equipo);
            bolsa.remove(indiceObjeto);
            return resultado;
        } else {
            if (indiceJavaling < 0 || indiceJavaling >= 6 || equipo[indiceJavaling] == null) {
                return "Javaling inválido.";
            }
            
            String resultado = objeto.usar(equipo[indiceJavaling]);
            bolsa.remove(indiceObjeto);
            return resultado;
        }
    }
    
    /*
     * Comprueba si todos los Javalings del equipo están derrotados.
     * Return: true si todos los Javalings están derrotados, false en caso contrario
    */
    public boolean todosDerrotados() {
        for (int i = 0; i < 6; i++) {
            if (equipo[i] != null && !equipo[i].estaDerrotado()) {
                return false;
            }
        }
        return true;
    }
    
    /*
     * Selecciona automáticamente el siguiente Javaling no derrotado como activo.
     * Return: true si se pudo seleccionar un Javaling, false si todos están derrotados
    */
    public boolean seleccionarSiguienteJavalingActivo() {
        for (int i = 0; i < 6; i++) {
            if (equipo[i] != null && !equipo[i].estaDerrotado()) {
                javalingActivo = i;
                return true;
            }
        }
        return false;
    }
    
    /*
     * Cura a todos los Javalings del equipo completamente.
    */
    public void curarEquipo() {
        for (int i = 0; i < 6; i++) {
            if (equipo[i] != null) {
                equipo[i].curarCompleto();
            }
        }
    }
    
    /*
     * Avanza al siguiente piso, incrementando el contador de pisos.
    */
    public void avanzarPiso() {
        pisoActual = new Piso(pisoActual.numPiso + 1);
    }
    
    /*
     * Sube 2 niveles a todos los Javalings del equipo por una victoria.
    */
    public void subirNivelPorVictoria() {
        for (int i = 0; i < 6; i++) {
            if (equipo[i] != null) {
                equipo[i].subirNivel(2);
            }
        }
    }
    
    /*
     * Sube 1 nivel a todos los Javalings del equipo por una captura.
    */
    public void subirNivelPorCaptura() {
        for (int i = 0; i < 6; i++) {
            if (equipo[i] != null) {
                equipo[i].subirNivel(1);
            }
        }
    }
    
    /*
     * Obtiene el nombre del jugador.
     * Return: El nombre del jugador
    */
    public String getNombre() {
        return nombre;
    }
    
    /*
     * Obtiene el equipo de Javalings del jugador.
     * Return: Array con los Javalings del equipo
    */
    public Javaling[] getEquipo() {
        return equipo;
    }
    
    /*
     * Obtiene la bolsa con los objetos del jugador.
     * Return: Lista con los objetos en la bolsa
    */
    public List<Objeto> getBolsa() {
        return bolsa;
    }
    
    /*
     * Obtiene el índice del Javaling activo en el equipo.
     * Return: El índice del Javaling activo
    */
    public int getJavalingActivo() {
        return javalingActivo;
    }
    
    /*
     * Obtiene la cantidad de Javalings en el equipo.
     * Return: La cantidad de Javalings no nulos en el equipo
    */
    public int getCantidadJavalings() {
        int count = 0;
        for (int i = 0; i < 6; i++) {
            if (equipo[i] != null) {
                count++;
            }
        }
        return count;
    }
    
    /*
     * Obtiene el número del piso actual.
     * Return: El número del piso actual
    */
    public int getPisoActual() {
        return pisoActual.numPiso;
    }
    
    /*
     * Establece el piso actual del jugador.
     * Parametro 1: int numeroPiso: El número del nuevo piso actual
    */
    public void setPisoActual(int numeroPiso) {
        this.pisoActual = new Piso(numeroPiso);
    }
}