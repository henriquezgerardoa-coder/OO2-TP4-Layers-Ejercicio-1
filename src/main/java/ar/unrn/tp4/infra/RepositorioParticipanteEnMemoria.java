package ar.unrn.tp4.infra;

import ar.unrn.tp4.model.Participante;
import ar.unrn.tp4.model.RepositorioParticipante;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RepositorioParticipanteEnMemoria implements RepositorioParticipante {
    private final List<Participante> participantes = new ArrayList<>();

    @Override
    public void guardar(Participante participante) {
        participantes.add(participante);
    }

    public List<Participante> todos() {
        return Collections.unmodifiableList(participantes);
    }
}

