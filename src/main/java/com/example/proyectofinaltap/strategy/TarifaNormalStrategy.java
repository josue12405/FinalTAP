package com.example.proyectofinaltap.strategy;

/**
 * Estrategia de cobro estándar sin descuentos (estancias de 1 a 2 noches).
 *
 * @author Josué Abraham Barrera Jiménez
 * @version 1.0
 */
public class TarifaNormalStrategy implements CalculoTarifaStrategy {

    /**
     * Constructor por defecto.
     */
    public TarifaNormalStrategy() {
    }

    @Override
    public double calcularTotal(double precioNoche, long noches) {
        return precioNoche * noches;
    }

    @Override
    public String getDescripcion() {
        return "Tarifa Estándar";
    }
}