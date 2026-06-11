package es.us.lsi;

public interface SensorSenal5G {
    // Devuelve la potencia de la señal en dBm (ej: -80.0 es buena, -110.0 es mala)
    double medirPotencia();
}