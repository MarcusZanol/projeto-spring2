package br.edu.fag.projeto_spring.domain.repository;

import br.edu.fag.projeto_spring.domain.entity.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
    Optional<Turma> findFirstByNomeIgnoreCase(String nome);
    List<Turma> findByPeriodoIgnoreCase(String periodo);
    List<Turma> findByCursoIgnoreCase(String curso);
}
