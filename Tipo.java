/*
 * Enumeración que define los tipos elementales de los Javalings.
 * Cada tipo tiene ventajas y desventajas contra otros tipos.
*/
public enum Tipo {
    AGUA,
    FUEGO,
    PLANTA,
    DRAGON;
    
    /*
     * Calcula la efectividad de este tipo contra otro tipo objetivo.
     * Parametro 1: Tipo tipoObjetivo: El tipo objetivo contra el que se compara
     * Return: Factor de efectividad: 2.0 (superefectivo), 0.5 (poco efectivo), 1.0 (neutral)
    */
    public double efectividadContra(Tipo tipoObjetivo) {
        if (this == AGUA) {
            if (tipoObjetivo == FUEGO) return 2.0;
            if (tipoObjetivo == PLANTA || tipoObjetivo == DRAGON) return 0.5;
        } else if (this == FUEGO) {
            if (tipoObjetivo == PLANTA) return 2.0;
            if (tipoObjetivo == AGUA || tipoObjetivo == DRAGON) return 0.5;
        } else if (this == PLANTA) {
            if (tipoObjetivo == AGUA) return 2.0;
            if (tipoObjetivo == FUEGO || tipoObjetivo == DRAGON) return 0.5;
        } else if (this == DRAGON) {
            if (tipoObjetivo == DRAGON) return 2.0;
        }
        return 1.0;
    }
}
