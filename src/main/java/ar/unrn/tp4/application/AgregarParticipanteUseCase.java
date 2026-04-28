package ar.unrn.tp4.application;

import ar.unrn.tp4.model.Participante;
import ar.unrn.tp4.model.RepositorioParticipante;

public class AgregarParticipanteUseCase implements AgregarParticipanteInputPort {
    private final RepositorioParticipante repositorio;

    public AgregarParticipanteUseCase(RepositorioParticipante repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void ejecutar(String nombre, String telefono, String region) {
        Participante participante = Participante.crear(nombre, telefono, region);
        repositorio.guardar(participante);
    }
}

