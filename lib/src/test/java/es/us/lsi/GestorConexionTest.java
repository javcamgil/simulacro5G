package es.us.lsi;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class GestorConexionTest {

    @Test
    public void testSenalExcelente() {
        SensorSenal5G sensorFalso = mock(SensorSenal5G.class);
        // Simulamos una señal muy fuerte (-60 dBm)
        when(sensorFalso.medirPotencia()).thenReturn(-60.0);
        
        GestorConexion gestor = new GestorConexion(sensorFalso);
        
        // Debe permitir la conexión
        assertTrue(gestor.permitirSesionDatos());
    }

    @Test
    public void testSenalPesima() {
        SensorSenal5G sensorFalso = mock(SensorSenal5G.class);
        // Simulamos una señal muy débil (-105 dBm)
        when(sensorFalso.medirPotencia()).thenReturn(-105.0);
        
        GestorConexion gestor = new GestorConexion(sensorFalso);
        
        // NO debe permitir la conexión
        assertFalse(gestor.permitirSesionDatos());
    }
}