package poo.biblioteca.service;

import poo.biblioteca.exception.NotFoundException;
import poo.biblioteca.model.Autor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AutorService {
    private final Map<Long, Autor> autores = new HashMap<>();

    public Autor cadastrarAutor(String nome) {
        Autor a = new Autor(nome);
        autores.put(a.getId(), a);
        return a;
    }

    public Autor buscarAutorById(Long id) {
        Autor a = autores.get(id);
        if (a == null) throw new NotFoundException("Autor não encotrado " + id);
        return a;
    }

    public List<Autor> findAllAutores() {
        return new ArrayList<>(autores.values());
    }
}
