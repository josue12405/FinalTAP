/**
 * Módulo principal de la aplicación de gestión hotelera Grand Horizon.
 * Implementa arquitectura MVC + DAO, programación genérica y patrones de diseño en JavaFX.
 */
module com.example.proyectofinaltap {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.proyectofinaltap to javafx.fxml;
    opens com.example.proyectofinaltap.controller to javafx.fxml;
    opens com.example.proyectofinaltap.model to javafx.base, javafx.fxml;

    exports com.example.proyectofinaltap;
    exports com.example.proyectofinaltap.controller;
    exports com.example.proyectofinaltap.dao;
    exports com.example.proyectofinaltap.factory;
    exports com.example.proyectofinaltap.model;
    exports com.example.proyectofinaltap.strategy;
}