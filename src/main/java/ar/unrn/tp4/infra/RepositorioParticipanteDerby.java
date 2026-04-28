package ar.unrn.tp4.infra;

import ar.unrn.tp4.model.ErrorDePersistencia;
import ar.unrn.tp4.model.Participante;
import ar.unrn.tp4.model.RepositorioParticipante;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RepositorioParticipanteDerby implements RepositorioParticipante, AutoCloseable {
    private final Connection dbConn;

    public RepositorioParticipanteDerby(String url, String user, String password) throws SQLException {
        this.dbConn = DriverManager.getConnection(url, user, password);
    }

    @Override
    public void guardar(Participante participante) {
        try (PreparedStatement st = dbConn.prepareStatement("insert into participantes(nombre, telefono, region) values(?,?,?)")) {
            st.setString(1, participante.nombre());
            st.setString(2, participante.telefono());
            st.setString(3, participante.region());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new ErrorDePersistencia("No se pudo guardar el participante", e);
        }
    }

    @Override
    public void close() {
        try {
            dbConn.close();
        } catch (SQLException e) {
            throw new ErrorDePersistencia("No se pudo cerrar la conexion con la base de datos", e);
        }
    }
}

