package ar.unrn.tp4.infra;

import ar.unrn.tp4.model.Participante;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositorioParticipanteEnMemoriaTest {

    @Test
    void guardaYDevuelveParticipante() {
        RepositorioParticipanteEnMemoria repositorio = new RepositorioParticipanteEnMemoria();
        Participante participante = Participante.crear("Ana", "1234-123456", "China");

        repositorio.guardar(participante);
        List<Participante> guardados = repositorio.todos();

        assertEquals(1, guardados.size());
        assertEquals("Ana", guardados.get(0).nombre());
        assertEquals("1234-123456", guardados.get(0).telefono());
        assertEquals("China", guardados.get(0).region());
    }

    @Test
    void mantieneOrdenDeInsercion() {
        RepositorioParticipanteEnMemoria repositorio = new RepositorioParticipanteEnMemoria();

        repositorio.guardar(Participante.crear("Ana", "1234-123456", "China"));
        repositorio.guardar(Participante.crear("Luis", "5678-654321", "US"));

        List<Participante> guardados = repositorio.todos();

        assertEquals(2, guardados.size());
        assertEquals("Ana", guardados.get(0).nombre());
        assertEquals("Luis", guardados.get(1).nombre());
    }

    @Test
    void todosDevuelveListaNoModificable() {
        RepositorioParticipanteEnMemoria repositorio = new RepositorioParticipanteEnMemoria();
        repositorio.guardar(Participante.crear("Ana", "1234-123456", "China"));

        List<Participante> guardados = repositorio.todos();

        assertThrows(UnsupportedOperationException.class,
                () -> guardados.add(Participante.crear("Luis", "5678-654321", "US")));
    }

    @Test
    void guardarNoEscribeEnStdout() {
        RepositorioParticipanteEnMemoria repositorio = new RepositorioParticipanteEnMemoria();
        ByteArrayOutputStream salidaCapturada = new ByteArrayOutputStream();
        PrintStream salidaOriginal = System.out;

        try {
            System.setOut(new PrintStream(salidaCapturada));
            repositorio.guardar(Participante.crear("Ana", "1234-123456", "China"));
        } finally {
            System.setOut(salidaOriginal);
        }

        assertTrue(salidaCapturada.toString().isEmpty());
    }
}

