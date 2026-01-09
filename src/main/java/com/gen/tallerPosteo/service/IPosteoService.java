package com.gen.tallerPosteo.service;

import com.gen.tallerPosteo.model.Posteo;

import java.util.List;
import java.util.Optional;

public interface IPosteoService {
    List<Posteo> obtenerPosteos();
    Optional<Posteo> obtenerPosteosPorId(Long id);
    void guardarPublicacion(Posteo posteo);
    void deletPosteo(Long id);
    void editarPosteo(Long id, Posteo posteoActualizado);
}
