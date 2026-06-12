package us.dit.muit.fs.gestordispositivos.control;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorDispositivosCentroTest {

    @Test
    void testEnviarMantenimientoLanzaExcepcionSiNoHayLibres() {
    	GestorDispositivosCentro gestor = new GestorDispositivosCentro("Centro Sevilla", null);
        
        String idDispositivo = "DISP-1";
        String tipoDispositivo = "Respirador"; 
        String idPaciente = "PAC-100"; 
        
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> gestor.enviarMantenimiento(idDispositivo),
            "Debe lanzar IllegalArgumentException al no haber repuestos libres"
        );

        String mensajeEsperado = "Dispositivos de tipo " + tipoDispositivo + " no disponibles para reasignar al paciente " + idPaciente;
        assertEquals(mensajeEsperado, exception.getMessage());
    }
}