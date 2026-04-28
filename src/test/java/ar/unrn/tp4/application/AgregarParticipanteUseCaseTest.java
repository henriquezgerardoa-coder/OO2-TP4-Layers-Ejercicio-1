package ar.unrn.tp4.application;

import ar.unrn.tp4.model.ErrorDePersistencia;
import ar.unrn.tp4.model.Participante;
import ar.unrn.tp4.model.RepositorioParticipante;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AgregarParticipanteUseCaseTest {

    @Test
    void guardaParticipanteCuandoLosDatosSonValidos() {
        RepositorioFake repositorio = new RepositorioFake();
        AgregarParticipanteUseCase useCase = new AgregarParticipanteUseCase(repositorio);

        useCase.ejecutar("Ana", "1234-123456", "China");

        assertEquals(1, repositorio.cantidadGuardados());
        Participante guardado = repositorio.ultimoGuardado();
        assertNotNull(guardado);
        assertEquals("Ana", guardado.nombre());
        assertEquals("1234-123456", guardado.telefono());
        assertEquals("China", guardado.region());
    }

    @Test
    void noGuardaCuandoLosDatosSonInvalidos() {
        RepositorioFake repositorio = new RepositorioFake();
        AgregarParticipanteUseCase useCase = new AgregarParticipanteUseCase(repositorio);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> useCase.ejecutar("", "1234-123456", "China"));

        assertEquals("Debe cargar un nombre", ex.getMessage());
        assertEquals(0, repositorio.cantidadGuardados());
    }

    @Test
    void propagaErrorDePersistenciaDelRepositorio() {
        RepositorioParticipante repositorioQueFalla = participante -> {
            throw new ErrorDePersistencia("fallo", new RuntimeException("simulado"));
        };
        AgregarParticipanteUseCase useCase = new AgregarParticipanteUseCase(repositorioQueFalla);

        ErrorDePersistencia ex = assertThrows(ErrorDePersistencia.class,
                () -> useCase.ejecutar("Ana", "1234-123456", "China"));

        assertEquals("fallo", ex.getMessage());
    }

    private static class RepositorioFake implements RepositorioParticipante {
        private Participante ultimoGuardado;
        private int cantidadGuardados;

        @Override
        public void guardar(Participante participante) {
            this.ultimoGuardado = participante;
            this.cantidadGuardados++;
        }

        int cantidadGuardados() {
            return cantidadGuardados;
        }

        Participante ultimoGuardado() {
            return ultimoGuardado;
        }
    }
}

