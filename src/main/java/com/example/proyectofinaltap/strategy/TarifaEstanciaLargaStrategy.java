package com.example.proyectofinaltap.strategy;

/**
 * Estrategia promocional que aplica un 15% de descuento en estancias de 3 noches o más.
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class TarifaEstanciaLargaStrategy implements CalculoTarifaStrategy {

    private static final double DESCUENTO = 0.15;

    /**
     * Constructor por defecto.
     */
    public TarifaEstanciaLargaStrategy() {
    }

    @Override
    public double calcularTotal(double precioNoche, long noches) {
        double subtotal = precioNoche * noches;
        return subtotal * (1.0 - DESCUENTO);
    }

    @Override
    public String getDescripcion() {
        return "Tarifa Estancia Larga (-15%)";
    }
}