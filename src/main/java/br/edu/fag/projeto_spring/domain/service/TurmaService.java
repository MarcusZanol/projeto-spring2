package br.edu.fag.projeto_spring.domain.service;

import br.edu.fag.projeto_spring.api.dto.TurmaDto;
import br.edu.fag.projeto_spring.domain.entity.Turma;
import br.edu.fag.projeto_spring.domain.exception.BadRequestException;
import br.edu.fag.projeto_spring.domain.exception.NotFoundException;
import br.edu.fag.projeto_spring.domain.repository.TurmaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TurmaService {
    private final TurmaRepository repository;
    public TurmaService(TurmaRepository repository) { this.repository = repository; }
    private TurmaDto toDto(Turma t) { return new TurmaDto(t.getId(), t.getNome(), t.getPeriodo(), t.getCurso()); }
    private Turma toEntity(TurmaDto dto) { return new Turma(dto.id(), dto.nome(), dto.periodo(), dto.curso()); }
    @Transactional
    public TurmaDto criar(TurmaDto dto) {
        if (dto == null) throw new BadRequestException("Corpo da requisição ausente");
        Turma salvo = repository.save(toEntity(dto));
        return toDto(salvo);
    }
    @Transactional(readOnly = true)
    public TurmaDto buscarPorId(Long id) {
        Turma t = repository.findById(id).orElseThrow(() -> new NotFoundException("Turma não encontrada"));
        return toDto(t);
    }
    @Transactional(readOnly = true)
    public List<TurmaDto> listarTodas() {
        List<Turma> lista = repository.findAll();
        if (lista.isEmpty()) throw new NotFoundException("Nenhuma turma cadastrada");
        return lista.stream().map(this::toDto).toList();
    }
    @Transactional(readOnly = true)
    public TurmaDto buscarPorNome(String nome) {
        Turma t = repository.findFirstByNomeIgnoreCase(nome)
                .orElseThrow(() -> new NotFoundException("Nenhuma turma com o nome informado"));
        return toDto(t);
    }
    @Transactional(readOnly = true)
    public List<TurmaDto> buscarPorPeriodo(String periodo) {
        List<Turma> lista = repository.findByPeriodoIgnoreCase(periodo);
        if (lista.isEmpty()) throw new NotFoundException("Nenhuma turma no período informado");
        return lista.stream().map(this::toDto).toList();
    }
    @Transactional(readOnly = true)
    public List<TurmaDto> buscarPorCurso(String curso) {
        List<Turma> lista = repository.findByCursoIgnoreCase(curso);
        if (lista.isEmpty()) throw new NotFoundException("Nenhuma turma para o curso informado");
        return lista.stream().map(this::toDto).toList();
    }
    @Transactional
    public void deletarPorId(Long id) {
        if (!repository.existsById(id)) throw new NotFoundException("Turma não encontrada");
        repository.deleteById(id);
    }
}
