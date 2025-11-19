package com.salesianostriana.tarea3.model;

public record CrearMonumentoCmd(
        String isoCode,
        String pais,
        String localizacion,
        String nombre,
        String descripcion,
        String url
) {

    public Monument toEntity() {
        return Monument.builder()
                .isoCode(this.isoCode())
                .pais(this.pais())
                .nombre(this.nombre())
                .descripcion(this.descripcion())
                .localizacion(this.localizacion())
                .url(this.url())
                .build();
    }

}