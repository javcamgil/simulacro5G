package es.us.lsi;

public class GestorConexion {
    private SensorSenal5G sensor;

    public GestorConexion(SensorSenal5G sensor) {
        this.sensor = sensor;
    }

    public boolean permitirSesionDatos() {
        double potencia = sensor.medirPotencia();
        // Si la señal es mayor o igual a -90 dBm, la conexión es estable
        if (potencia >= -90.0) {
            return true;
        } else {
            return false;
        }
    }
}