package com.gerenciador.gerenciador_eventos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
public class EventoController {

    @Autowired
    private EventoRepository eventoRepository;

    @GetMapping
    public List<Evento> obterTodosEventos() {
        return eventoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Evento> obterEventoPorId(@PathVariable Long id) {
        return eventoRepository.findById(id);
    }

    @GetMapping("/by-date")
    public List<Evento> obterEventosPorData(@RequestParam LocalDate data) {
        return eventoRepository.findByDataGreaterThanEqual(data);
    }

    @PostMapping
    public Evento criarEvento(@RequestBody Evento evento) {
        return eventoRepository.save(evento);
    }

    @DeleteMapping("/{id}")
    public void deletarEvento(@PathVariable Long id) {
        eventoRepository.deleteById(id);
    }
}