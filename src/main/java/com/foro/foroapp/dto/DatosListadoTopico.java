package com.foro.foroapp.dto;

import java.time.LocalDateTime;

public record DatosListadoTopico(
        Long id,
        String titulo,
        LocalDateTime fechaCreacion,
        String autor,
        String curso
) {
}