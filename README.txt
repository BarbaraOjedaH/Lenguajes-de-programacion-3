Nombre: Bárbara Ojeda
Rol: 202373012-2

1. Requisitos previos:
   - Versión compilador javac utilizado: javac 21.0.7
   - Sistema operativo: Windows, macOS o Linux
   - Java Development Kit (JDK) instalado, versión 20 o superior
2. Archivos del proyecto:
   Asegúrese de que los siguientes archivos se encuentren en el mismo directorio:
   - Main.java: Punto de entrada del juego y lógica principal
   - Javaling.java: Clase base abstracta para las criaturas del juego
   - Agua.java, Fuego.java, Planta.java, Dragon.java: Tipos específicos de Javalings
   - Movimiento.java: Define los movimientos y ataques disponibles
   - Objeto.java: Gestión de objetos y elementos de inventario
   - Jugador.java: Representa al jugador y sus interacciones
   - Entrenador.java: Define el comportamiento de los oponentes en el juego
   - Batalla.java: Interfaz para las entidades que pueden participar en batallas
   - Piso.java: Gestiona los pisos y encuentros en el rascacielos
   - Tipo.java: Enumeración de tipos elementales con sus fortalezas y debilidades

3. Compilación y ejecución:
   - Abrir una terminal y navegar hasta la carpeta donde están los archivos.
   - Compilar el programa usando el comando: make compile.
   - Ejecutar el juego: make run.
   - Alternativamente, al finalizar la ejecución puede usar: make clean.

4. Cómo jugar:
   - Al iniciar, ingrese su nombre y elija su primer Javaling (Agua, Fuego o Planta).
   - Explore los pisos del rascacielos, donde podrá:
      - Pelear contra entrenadores
      - Capturar Javalings salvajes
      - Encontrar objetos útiles
      - Visitar Centros Sansanito para recuperar salud
   - Durante las batallas puede:
      - Atacar usando los movimientos de su Javaling
      - Usar objetos para curar o mejorar a sus Javalings
      - Cambiar entre los Javalings de su equipo
   - Los tipos de Javalings tienen ventajas y desventajas entre sí:
      - Agua es fuerte contra Fuego, débil contra Planta y Dragón
      - Fuego es fuerte contra Planta, débil contra Agua y Dragón
      - Planta es fuerte contra Agua, débil contra Fuego y Dragón
      - Dragón es fuerte contra otros Dragones
   - El objetivo final es derrotar al Campeón Javaling que aparece después del piso 30.

5. Características especiales:
   - El juego tiene un sistema aleatorio para los encuentros
   - La dificultad aumenta a medida que se avanza en los pisos
   - El tipo Dragón es raro y poderoso, pero difícil de obtener
   - Los Centros Sansanito aparecen cada 10 pisos para restaurar la salud de tu equipo