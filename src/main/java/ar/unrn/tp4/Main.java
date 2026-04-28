package ar.unrn.tp4;

import java.awt.EventQueue;
import java.sql.SQLException;

import ar.unrn.tp4.application.AgregarParticipanteUseCase;
import ar.unrn.tp4.infra.RepositorioParticipanteDerby;
import ar.unrn.tp4.infra.RepositorioParticipanteEnMemoria;
import ar.unrn.tp4.model.RepositorioParticipante;
import ar.unrn.tp4.ui.AgregarParticipante;

public class Main {
    public static void main(String[] args) {
        RepositorioParticipante repositorio = crearRepositorio();
        AgregarParticipanteUseCase useCase = new AgregarParticipanteUseCase(repositorio);

        EventQueue.invokeLater(() -> new AgregarParticipante(useCase));
    }
    private static RepositorioParticipante crearRepositorio() {
        String url = leerConfig("db.url", "DB_URL", "jdbc:derby://localhost:1527/participantes");
        String user = leerConfig("db.user", "DB_USER", "app");
        String password = leerConfig("db.password", "DB_PASSWORD", "app");
        try {
            RepositorioParticipanteDerby repositorio = new RepositorioParticipanteDerby(url, user, password);
            Runtime.getRuntime().addShutdownHook(new Thread(repositorio::close));
            System.out.println("[INFO] Conectado a Derby.");
            return repositorio;
        } catch (SQLException e) {
            System.out.println("[AVISO] Derby no disponible, usando repositorio en memoria: " + e.getMessage());
            return new RepositorioParticipanteEnMemoria();
        }
    }
    private static String leerConfig(String propiedad, String variableEntorno, String valorPorDefecto) {
        String porPropiedad = System.getProperty(propiedad);
        if (porPropiedad != null && !porPropiedad.isBlank()) {
            return porPropiedad;
        }
        String porEntorno = System.getenv(variableEntorno);
        if (porEntorno != null && !porEntorno.isBlank()) {
            return porEntorno;
        }
        return valorPorDefecto;
    }
}