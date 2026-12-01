package com.example.proyectofinaltap.strategy;

/**
 * Interfaz del patrón de diseño Strategy para definir algoritmos intercambiables
 * de cálculo de costos de hospedaje según la duración o promociones vigentes.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public interface CalculoTarifaStrategy {

    /**
     * Calcula el importe total de la estancia.
     *
     * @param precioNoche Tarifa base por noche de la habitación.
     * @param noches      Cantidad de noches de la reservación.
     * @return Importe total calculado.
     */
    double calcularTotal(double precioNoche, long noches);

    /**
     * Devuelve una etiqueta descriptiva de la tarifa aplicada.
     *
     * @return Nombre de la estrategia aplicada.
     */
    String getDescripcion();
}