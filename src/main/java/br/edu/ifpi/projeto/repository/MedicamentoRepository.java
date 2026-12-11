package br.edu.ifpi.projeto.repository;

import br.edu.ifpi.projeto.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {

    // RF06: busca por nome (parcial, sem diferenciar maiúsculas)
    List<Medicamento> findByNomeContainingIgnoreCase(String nome);

    // RF06: estoque baixo
    List<Medicamento> findByQuantidadeEstoqueLessThan(Integer quantidade);
}