import java.util.Scanner;
import java.util.Random;
/*
 * Clase principal que contiene el punto de entrada del juego.
   Gestiona la inicialización, flujo del juego y lógica principal.
*/
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    private static Jugador jugador;

    /*
     * Método principal que inicia el juego.
     * Parametro 1: String[] args: Argumentos de la línea de comandos.
    */
    public static void main(String[] args) {
        mostrarIntroduccion();
        iniciarJuego();

        boolean juegoTerminado = false;
        while (!juegoTerminado) {
            Piso piso = new Piso(jugador.getPisoActual());
            
            System.out.println("\n=========================================");
            System.out.println("Has llegado al piso " + piso.getNumeroPiso());
            
            if (piso.esCentroSansanito()) {
                System.out.println(piso.procesarCentroSansanito(jugador));
                jugador.avanzarPiso();
                continue;
            }
            
            boolean encuentroCampeon = piso.encontrarCampeon();
            if (encuentroCampeon) {
                System.out.println("¡¡¡ATENCIÓN!!! ¡EL CAMPEÓN JAVALING HA APARECIDO!");
                System.out.println("Prepárate para la batalla final...");
                
                Entrenador campeon = piso.crearEntrenador(true);
                boolean victoria = realizarBatalla(campeon);
                
                if (victoria) {
                    System.out.println("\n¡FELICIDADES! ¡Has derrotado al Campeón Javaling!");
                    System.out.println("Te has convertido en leyenda y has ganado los $100,000,000 CLP!");
                    System.out.println("¡Ahora puedes dejar tu trabajo esclavizante en mcSansano!");
                    juegoTerminado = true;
                } else {
                    System.out.println("\nHas sido derrotado por el Campeón Javaling.");
                    System.out.println("Tu aventura ha terminado...");
                    juegoTerminado = true;
                }
                continue;
            }

            System.out.println("¿Qué deseas hacer?");
            String[] opciones = piso.getOpcionesPiso();

            for (int i = 0; i < opciones.length; i++) {
                System.out.println((i + 1) + ". " + opciones[i]);
            }
            
            int eleccion = obtenerEnteroEnRango(1, opciones.length);
            
            switch (opciones[eleccion - 1]) {
                case "Pelear":
                    Entrenador entrenador = piso.crearEntrenador(false);
                    System.out.println("\n¡El entrenador " + entrenador.getNombre() + " te desafía a una batalla!");
                    
                    boolean victoria = realizarBatalla(entrenador);
                    
                    if (victoria) {
                        System.out.println("\n¡Has derrotado al entrenador " + entrenador.getNombre() + "!");
                        Objeto recompensa = Objeto.generarObjetoAleatorio();
                        jugador.añadirObjeto(recompensa);
                        System.out.println("Has obtenido: " + recompensa.getNombre());
                        
                        jugador.subirNivelPorVictoria();
                        System.out.println("¡Todos tus Javalings han subido 2 niveles!");
                    } else {
                        if (jugador.todosDerrotados()) {
                            System.out.println("\nHas sido derrotado por el entrenador " + entrenador.getNombre() + ".");
                            System.out.println("Todos tus Javalings han sido derrotados...");
                            juegoTerminado = true;
                            continue;
                        }
                    }
                    break;
                    
                case "Capturar":
                    Javaling salvaje = piso.crearJavalingSalvaje();
                    System.out.println("\n¡Un " + salvaje.getTipo() + " salvaje apareció!");
                    System.out.println(salvaje);
                    
                    boolean encuentroFinalizado = false;
                    
                    while (!encuentroFinalizado) {
                        System.out.println("\n¿Qué deseas hacer?");
                        System.out.println("1. Capturar");
                        System.out.println("2. Huir");
                        
                        eleccion = obtenerEnteroEnRango(1, 2);
                        
                        if (eleccion == 1) {
                            int indiceReemplazo = -1;                            
                            if (jugador.getCantidadJavalings() >= 6) {
                                System.out.println("\nTu equipo está lleno. ¿Deseas reemplazar algún Javaling de tu equipo?");
                                System.out.println("1. Sí");
                                System.out.println("2. No");
                                
                                int elegirReemplazo = obtenerEnteroEnRango(1, 2);
                                
                                if (elegirReemplazo == 1) {
                                    System.out.println("\nElige qué Javaling deseas reemplazar:");
                                    Javaling[] equipo = jugador.getEquipo();
                                    for (int i = 0; i < jugador.getCantidadJavalings(); i++) {
                                        System.out.println((i + 1) + ". " + equipo[i].getNombre() + 
                                                         " [" + equipo[i].getTipo() + "] - Nivel " + 
                                                         equipo[i].getNivel());
                                    }
                                    
                                    indiceReemplazo = obtenerEnteroEnRango(1, jugador.getCantidadJavalings()) - 1;
                                    System.out.println("\nHas decidido reemplazar a " + equipo[indiceReemplazo].getNombre());
                                } else {
                                    System.out.println("\nHas decidido mantener tu equipo actual.");
                                    encuentroFinalizado = true;
                                    continue;
                                }
                            }
                            
                            if (random.nextInt(100) < 40) {
                                encuentroFinalizado = true;
                                
                                String nombreJavaling;
                                
                                System.out.print("\nIngresa un nombre para tu nuevo Javaling: ");
                                nombreJavaling = scanner.nextLine().trim();
                                
                                if (nombreJavaling.isEmpty()) {
                                    nombreJavaling = "Salvaje" + (random.nextInt(100) + 1);
                                    System.out.println("Usando nombre predeterminado: " + nombreJavaling);
                                }
                                
                                salvaje.setNombre(nombreJavaling);
                                
                                if (jugador.getCantidadJavalings() >= 6) {
                                    Javaling[] equipo = jugador.getEquipo();
                                    String nombreReemplazado = equipo[indiceReemplazo].getNombre();
                                    jugador.reemplazarJavaling(indiceReemplazo, salvaje);
                                    System.out.println("\n¡" + nombreJavaling + " ha reemplazado a " + nombreReemplazado + " en tu equipo!");
                                } else {
                                    jugador.añadirJavaling(salvaje);
                                    System.out.println("\n¡" + nombreJavaling + " se ha unido a tu equipo!");
                                }                                
                                jugador.subirNivelPorCaptura();
                                System.out.println("¡Todos tus Javalings han subido 1 nivel!");
                            } else {
                                System.out.println("\n¡No has podido capturar al Javaling!");                                
                                if (random.nextInt(100) < 30) {
                                    System.out.println("¡El Javaling ha escapado!");
                                    encuentroFinalizado = true;
                                } else {
                                    System.out.println("El Javaling sigue ahí. Puedes intentar capturarlo de nuevo o huir.");
                                }
                            }
                        } else { 
                            System.out.println("\nHas huido del encuentro.");
                            encuentroFinalizado = true;
                        }
                    }
                    break;
                    
                case "Objeto":
                    Objeto nuevoObjeto = piso.crearObjetoAleatorio();
                    jugador.añadirObjeto(nuevoObjeto);
                    System.out.println("\n¡Has encontrado un " + nuevoObjeto.getNombre() + "!");
                    break;
            }            
            jugador.avanzarPiso();
        }        
        System.out.println("\n¡Gracias por jugar!");
        scanner.close();
    }
    
    /*
     * Muestra la introducción del juego y la historia de fondo.
    */
    private static void mostrarIntroduccion() {
        System.out.println("===============================================");
        System.out.println("¡Bienvenido al desafío del Campeón Javaling!");
        System.out.println("===============================================");
        System.out.println("Un día luego de completar tu agotadora jornada en mcSansano");
        System.out.println("batallando por el sueldo mínimo, ves un panfleto que ilumina tu tarde:");
        System.out.println("\n«¡Demuestra tu temple y vence al Campeón Javaling!");
        System.out.println("Recompensa: $ 100 000 000 CLP.»\n");
        System.out.println("Seducido por la oportunidad, aceptas el reto y te adentras en un");
        System.out.println("rascacielos de más de 30 pisos repleto de criaturas combativas");
        System.out.println("— los Javaling — dispuesto a convertirte en leyenda");
        System.out.println("(y poder abandonar tu trabajo esclavizante).");
        System.out.println("===============================================");
    }
    
    /*
     * Inicializa el juego creando al jugador y su primer Javaling.
    */
    private static void iniciarJuego() {
        String nombreJugador;
        System.out.print("\nIngresa tu nombre: ");
        nombreJugador = scanner.nextLine().trim();
        if (nombreJugador.isEmpty()) {
            nombreJugador = "Aventurero";
            System.out.println("Usando nombre predeterminado: " + nombreJugador);
        }
        
        System.out.println("\nEl portero te recibe y te ofrece elegir tu primer compañero:");
        System.out.println("1. Tipo AGUA - Habilidad: Oleaje (daño adicional si recibió daño el turno anterior)");
        System.out.println("2. Tipo FUEGO - Habilidad: En Llamas (daño adicional después de 3 ataques)");
        System.out.println("3. Tipo PLANTA - Habilidad: Fotosíntesis (cura 5% de vida cada turno)");
        
        int eleccion = obtenerEnteroEnRango(1, 3);
        
        String nombreJavaling;
        System.out.print("\nIngresa un nombre para tu Javaling: ");
        nombreJavaling = scanner.nextLine().trim();
                
        Javaling inicial;
        switch (eleccion) {
            case 1:
                inicial = Agua.crear(nombreJavaling, 5);
                break;
            case 2:
                inicial = Fuego.crear(nombreJavaling, 5);
                break;
            case 3:
                inicial = Planta.crear(nombreJavaling, 5);
                break;
            default:
                inicial = Agua.crear(nombreJavaling, 5);
        }
        
        jugador = new Jugador(nombreJugador, inicial);
        
        System.out.println("\n¡Perfecto! " + nombreJavaling + " será tu primer compañero en esta aventura.");
                System.out.println("\nInformación de tu Javaling inicial:");
        System.out.println("Nombre: " + inicial.getNombre());
        System.out.println("Tipo: " + inicial.getTipo());
        System.out.println("HP: " + inicial.getHpActual() + "/" + inicial.getHpTotal());
        System.out.println("Velocidad: " + inicial.getVelocidad());
        System.out.println("Movimientos:");
        
        Movimiento[] movimientos = inicial.getMovimientos();
        for (int i = 0; i < movimientos.length; i++) {
            if (movimientos[i] != null) {
                System.out.println("  " + (i+1) + ". " + movimientos[i]);
            }
        }
        
        System.out.println("\n¡Comienza tu ascenso por el rascacielos!");
    }
    
    /*
     * Realiza una batalla entre el jugador y un entrenador.
     * Parametro 1: Entrenador entrenador: El entrenador contra el que se luchará
     * Return: true si el jugador ganó, false si perdió
    */
    private static boolean realizarBatalla(Entrenador entrenador) {
        System.out.println("\n========= BATALLA =========");
        if (entrenador.esCampeon()) {
            System.out.println("¡¡¡BATALLA CONTRA EL CAMPEÓN JAVALING!!!");
        } else {
            System.out.println("Entrenador: " + entrenador.getNombre());
        }
        System.out.println("Javalings: " + entrenador.getCantidadJavalings());
        System.out.println("==========================");
        
        while (true) {
            if (jugador.todosDerrotados()) {
                return false;
            }
            
            if (entrenador.todosDerrotados()) {
                return true;
            }
            
            Javaling javalingJugador = jugador.elegirJavalingActivo();
            Javaling javalingEntrenador = entrenador.elegirJavalingActivo();
            
            javalingJugador.activarEfectoEspecial();
            javalingEntrenador.activarEfectoEspecial();
            
            System.out.println("\n--- Turno de batalla ---");
            System.out.println("Tu " + javalingJugador.getNombre() + " (Nivel " + javalingJugador.getNivel() + 
                               ") [" + javalingJugador.getTipo() + "] - HP: " + 
                               javalingJugador.getHpActual() + "/" + javalingJugador.getHpTotal());
            System.out.println("VS");
            System.out.println(entrenador.getNombre() + ": " + javalingEntrenador.getNombre() + 
                              " (Nivel " + javalingEntrenador.getNivel() + ") [" + 
                              javalingEntrenador.getTipo() + "] - HP: " + 
                              javalingEntrenador.getHpActual() + "/" + javalingEntrenador.getHpTotal());
            
            System.out.println("\n¿Qué deseas hacer?");
            System.out.println("1. Atacar");
            System.out.println("2. Cambiar Javaling");
            System.out.println("3. Usar objeto");
            
            if (!entrenador.esCampeon()) {
                System.out.println("4. Escapar");
            }
            
            int maxOpcion = entrenador.esCampeon() ? 3 : 4;
            int eleccion = obtenerEnteroEnRango(1, maxOpcion);
            
            int indiceMov = -1;
            boolean turnoCompletado = false;
            
            switch (eleccion) {
                case 1: 
                    System.out.println("\nElige un movimiento:");
                    Movimiento[] movimientos = javalingJugador.getMovimientos();
                    for (int i = 0; i < movimientos.length; i++) {
                        if (movimientos[i] != null) {
                            System.out.println((i + 1) + ". " + movimientos[i]);
                        }
                    }

                    indiceMov = obtenerEnteroEnRango(1, 4) - 1;
                    while (javalingJugador.getMovimiento(indiceMov) == null) {
                        System.out.println("Movimiento inválido. Elige otro:");
                        indiceMov = obtenerEnteroEnRango(1, 4) - 1;
                    }                    
                    turnoCompletado = true;
                    break;
                    
                case 2:
                    System.out.println("\nElige un Javaling:");
                    Javaling[] equipo = jugador.getEquipo();
                    for (int i = 0; i < jugador.getCantidadJavalings(); i++) {
                        System.out.println((i + 1) + ". " + equipo[i].getNombre() + 
                                          " [" + equipo[i].getTipo() + "] - HP: " + 
                                          equipo[i].getHpActual() + "/" + equipo[i].getHpTotal() + 
                                          (equipo[i].estaDerrotado() ? " [Derrotado]" : ""));
                    }
                    
                    int indiceJavaling = obtenerEnteroEnRango(1, jugador.getCantidadJavalings()) - 1;
                    if (equipo[indiceJavaling].estaDerrotado()) {
                        System.out.println("¡No puedes elegir un Javaling derrotado!");
                        continue;
                    }
                    
                    if (indiceJavaling == jugador.getJavalingActivo()) {
                        System.out.println("¡Ese Javaling ya está en combate!");
                        continue;
                    }
                    
                    jugador.cambiarJavalingActivo(indiceJavaling);
                    javalingJugador = jugador.elegirJavalingActivo();
                    System.out.println("\n¡" + javalingJugador.getNombre() + " [" + javalingJugador.getTipo() + "], te elijo a ti!");
                    int indiceMovEntrenador = entrenador.decidirMovimiento(javalingJugador);
                    int dañoEntrenador = javalingEntrenador.atacar(javalingJugador, indiceMovEntrenador);
                    System.out.println("\n" + javalingEntrenador.getNombre() + " usa " + javalingEntrenador.getMovimiento(indiceMovEntrenador).getNombre() + " y causa " + dañoEntrenador + " de daño!");
                    
                    if (javalingJugador.estaDerrotado()) {
                        System.out.println("¡Tu " + javalingJugador.getNombre() + " ha sido derrotado!");
                        if (!jugador.seleccionarSiguienteJavalingActivo()) {
                            return false;
                        }
                        javalingJugador = jugador.elegirJavalingActivo();
                        System.out.println("¡" + javalingJugador.getNombre() + " [" + javalingJugador.getTipo() + "], te elijo a ti!");
                    }                    
                    continue;
                    
                case 3:
                    if (jugador.getBolsa().isEmpty()) {
                        System.out.println("\n¡No tienes objetos en la bolsa!");
                        continue;
                    }
                    
                    System.out.println("\nElige un objeto:");
                    for (int i = 0; i < jugador.getBolsa().size(); i++) {
                        System.out.println((i + 1) + ". " + jugador.getBolsa().get(i));
                    }
                    
                    int indiceObjeto = obtenerEnteroEnRango(1, jugador.getBolsa().size()) - 1;
                    Objeto objeto = jugador.getBolsa().get(indiceObjeto);
                    
                    if (objeto.getTipo().equals("caramelo")) {
                        System.out.println(jugador.usarObjeto(indiceObjeto, 0));
                    } else {
                        System.out.println("\nElige un Javaling para usar " + objeto.getNombre() + ":");
                        Javaling[] equipoJugador = jugador.getEquipo();
                        for (int i = 0; i < jugador.getCantidadJavalings(); i++) {
                            System.out.println((i + 1) + ". " + equipoJugador[i].getNombre() + " [" + equipoJugador[i].getTipo() + "] - HP: " + equipoJugador[i].getHpActual() + "/" + equipoJugador[i].getHpTotal() + (equipoJugador[i].estaDerrotado() ? " [Derrotado]" : ""));
                        }
                        
                        int indiceJavalingObjeto = obtenerEnteroEnRango(1, jugador.getCantidadJavalings()) - 1;
                        System.out.println(jugador.usarObjeto(indiceObjeto, indiceJavalingObjeto));
                    }
                    
                    int indiceMovEntrenador2 = entrenador.decidirMovimiento(javalingJugador);
                    int dañoEntrenador2 = javalingEntrenador.atacar(javalingJugador, indiceMovEntrenador2);
                    System.out.println("\n" + javalingEntrenador.getNombre() + " usa " + javalingEntrenador.getMovimiento(indiceMovEntrenador2).getNombre() + "y causa " + dañoEntrenador2 + " de daño!");
                    
                    if (javalingJugador.estaDerrotado()) {
                        System.out.println("¡Tu " + javalingJugador.getNombre() + " ha sido derrotado!");
                        if (!jugador.seleccionarSiguienteJavalingActivo()) {
                            return false;
                        }
                        javalingJugador = jugador.elegirJavalingActivo();
                        System.out.println("¡" + javalingJugador.getNombre() + " [" + javalingJugador.getTipo() + "], te elijo a ti!");
                    }                    
                    continue;
                    
                case 4:
                    System.out.println("\n¡Has escapado de la batalla!");
                    return false;
            }
            
            if (turnoCompletado) {
                boolean jugadorPrimero = javalingJugador.getVelocidad() >= javalingEntrenador.getVelocidad();
                int indiceMovEntrenador = entrenador.decidirMovimiento(javalingJugador);
                
                if (jugadorPrimero) {
                    int dañoJugador = javalingJugador.atacar(javalingEntrenador, indiceMov);
                    System.out.println("\nTu " + javalingJugador.getNombre() + " usa " + javalingJugador.getMovimiento(indiceMov).getNombre() + " y causa " + dañoJugador + " de daño!");
                    
                    if (javalingEntrenador.estaDerrotado()) {
                        System.out.println("¡" + javalingEntrenador.getNombre() + " ha sido derrotado!");
                        if (!entrenador.seleccionarSiguienteJavalingActivo()) {
                            return true;
                        }
                        javalingEntrenador = entrenador.elegirJavalingActivo();
                        System.out.println("Entrenador " + entrenador.getNombre() + " envía a " + javalingEntrenador.getNombre() + " [" + javalingEntrenador.getTipo() + "]!");
                        continue;
                    }
                    
                    int dañoEntrenador = javalingEntrenador.atacar(javalingJugador, indiceMovEntrenador);
                    System.out.println("\n" + javalingEntrenador.getNombre() + " usa " + javalingEntrenador.getMovimiento(indiceMovEntrenador).getNombre() + " y causa " + dañoEntrenador + " de daño!");
                    
                    if (javalingJugador.estaDerrotado()) {
                        System.out.println("¡Tu " + javalingJugador.getNombre() + " ha sido derrotado!");
                        if (!jugador.seleccionarSiguienteJavalingActivo()) {
                            return false; 
                        }
                        javalingJugador = jugador.elegirJavalingActivo();
                        System.out.println("¡" + javalingJugador.getNombre() + " [" + javalingJugador.getTipo() + "], te elijo a ti!");
                    }
                } else {
                    int dañoEntrenador = javalingEntrenador.atacar(javalingJugador, indiceMovEntrenador);
                    System.out.println("\n" + javalingEntrenador.getNombre() + " usa " + javalingEntrenador.getMovimiento(indiceMovEntrenador).getNombre() + " y causa " + dañoEntrenador + " de daño!");
                    
                    if (javalingJugador.estaDerrotado()) {
                        System.out.println("¡Tu " + javalingJugador.getNombre() + " ha sido derrotado!");
                        if (!jugador.seleccionarSiguienteJavalingActivo()) {
                            return false;
                        }
                        javalingJugador = jugador.elegirJavalingActivo();
                        System.out.println("¡" + javalingJugador.getNombre() + " [" + javalingJugador.getTipo() + "], te elijo a ti!");
                        continue;
                    }
                    
                    int dañoJugador = javalingJugador.atacar(javalingEntrenador, indiceMov);
                    System.out.println("\nTu " + javalingJugador.getNombre() + " usa " + javalingJugador.getMovimiento(indiceMov).getNombre() + " y causa " + dañoJugador + " de daño!");
                    
                    if (javalingEntrenador.estaDerrotado()) {
                        System.out.println("¡" + javalingEntrenador.getNombre() + " ha sido derrotado!");
                        if (!entrenador.seleccionarSiguienteJavalingActivo()) {
                            return true;
                        }

                        javalingEntrenador = entrenador.elegirJavalingActivo();
                        System.out.println("Entrenador " + entrenador.getNombre() + " envía a " + javalingEntrenador.getNombre() + " [" + javalingEntrenador.getTipo() + "]!");
                    }
                }
            }            
        }
    }  
    
    /*
     * Obtiene un entero ingresado por el usuario dentro de un rango específico.
     * Parametro 1: int min: El valor mínimo del rango
     * Parametro 2: int max: El valor máximo del rango
     * Return: El entero ingresado por el usuario
    */
    private static int obtenerEnteroEnRango(int min, int max) {
        int valor = min;
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.print("\nIngresa una opción (" + min + "-" + max + "): ");
            try {
                String input = scanner.nextLine().trim();
                valor = Integer.parseInt(input);
                if (valor >= min && valor <= max) {
                    entradaValida = true;
                } else {
                    System.out.println("Valor fuera de rango. Ingresa un número entre " + min + " y " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
            } catch (Exception e) {
                System.out.println("Error de entrada. Inténtalo de nuevo.");
            }
        }
        
        return valor;
    }
}