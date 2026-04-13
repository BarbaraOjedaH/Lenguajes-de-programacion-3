/*
 * Interfaz que define el comportamiento de un participante en una batalla.
   Cualquier clase que implemente esta interfaz debe ser capaz de elegir un Javaling activo para participar en una batalla.
*/
public interface Batalla {
    /*
     * Devuelve el Javaling activo para la batalla actual.
     * Return: El Javaling actualmente activo para la batalla
    */
    Javaling elegirJavalingActivo();
}