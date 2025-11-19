package com.salesianostriana.tarea3.model;

public record MonumentoResponse(
        Long id,
        String isoCode,
        String pais,
        String localizacion,
        String nombre,
        String descripcion,
        String url
) {

    public static MonumentoResponse of(Monument monument) {
        return new MonumentoResponse(
                monument.getId(),
                monument.getIsoCode(),
                monument.getPais(),
                monument.getLocalizacion(),
                monument.getNombre(),
                monument.getDescripcion(),
                monument.getUrl()
        );
    }
}