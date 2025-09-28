package br.edu.fag.projeto_spring.api.controller;

import br.edu.fag.projeto_spring.api.dto.TurmaDto;
import br.edu.fag.projeto_spring.domain.service.TurmaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {
    private final TurmaService service;
    public TurmaController(TurmaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<TurmaDto> criar(@RequestBody @Valid TurmaDto dto) {
        TurmaDto criada = service.criar(dto);
        return ResponseEntity.created(URI.create("/turmas/" + criada.id())).body(criada);
    }
    @GetMapping("/{id}")
    public ResponseEntity<TurmaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    @GetMapping
    public ResponseEntity<List<TurmaDto>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }
    @GetMapping("/nome/{nome}")
    public ResponseEntity<TurmaDto> buscarPorNome(@PathVariable String nome) {
        return ResponseEntity.ok(service.buscarPorNome(nome));
    }
    @GetMapping("/periodo/{periodo}")
    public ResponseEntity<List<TurmaDto>> buscarPorPeriodo(@PathVariable String periodo) {
        return ResponseEntity.ok(service.buscarPorPeriodo(periodo));
    }
    @GetMapping("/curso/{curso}")
    public ResponseEntity<List<TurmaDto>> buscarPorCurso(@PathVariable String curso) {
        return ResponseEntity.ok(service.buscarPorCurso(curso));
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) { service.deletarPorId(id); }
}
