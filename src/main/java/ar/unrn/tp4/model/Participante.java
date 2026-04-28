package ar.unrn.tp4.model;

import java.util.Set;

public final class Participante {
    private static final Set<String> REGIONES_VALIDAS = Set.of("China", "US", "Europa");

    private final String nombre;
    private final String telefono;
    private final String region;

    private Participante(String nombre, String telefono, String region) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.region = region;
    }

    public static Participante crear(String nombre, String telefono, String region) {
        String nombreNormalizado = normalizar(nombre);
        String telefonoNormalizado = normalizar(telefono);
        String regionNormalizada = normalizar(region);

        if (nombreNormalizado.isEmpty()) {
            throw new IllegalArgumentException("Debe cargar un nombre");
        }
        if (telefonoNormalizado.isEmpty()) {
            throw new IllegalArgumentException("Debe cargar un telefono");
        }
        if (!telefonoNormalizado.matches("\\d{4}-\\d{6}")) {
            throw new IllegalArgumentException("El telefono debe ingresarse de la siguiente forma: NNNN-NNNNNN");
        }
        if (!REGIONES_VALIDAS.contains(regionNormalizada)) {
            throw new IllegalArgumentException("Region desconocida. Las conocidas son: China, US, Europa");
        }

        return new Participante(nombreNormalizado, telefonoNormalizado, regionNormalizada);
    }

    private static String normalizar(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.trim();
    }

    public String nombre() {
        return nombre;
    }

    public String telefono() {
        return telefono;
    }

    public String region() {
        return region;
    }
}

