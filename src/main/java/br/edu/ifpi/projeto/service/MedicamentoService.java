package br.edu.ifpi.projeto.service;

import br.edu.ifpi.projeto.model.Medicamento;
import br.edu.ifpi.projeto.repository.MedicamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicamentoService {

    private final MedicamentoRepository repository;

    public MedicamentoService(MedicamentoRepository repository) {
        this.repository = repository;
    }

    // RF01
    public Medicamento cadastrar(Medicamento medicamento) {
        medicamento.setId(null); // garante que será um novo registro
        return repository.save(medicamento);
    }

    // RF02
    public List<Medicamento> listar() {
        return repository.findAll();
    }

    // RF03
    public Optional<Medicamento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // RF04: busca o registro, altera os atributos e salva, preservando o ID
    public Optional<Medicamento> atualizar(Long id, Medicamento dados) {
        return repository.findById(id).map(existente -> {
            existente.setNome(dados.getNome());
            existente.setDescricao(dados.getDescricao());
            existente.setPreco(dados.getPreco());
            existente.setQuantidadeEstoque(dados.getQuantidadeEstoque());
            existente.setDataValidade(dados.getDataValidade());
            return repository.save(existente);
        });
    }

    // RF05: verifica se existe antes de remover
    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    // RF06
    public List<Medicamento> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    // RF06
    public List<Medicamento> estoqueBaixo(Integer limite) {
        return repository.findByQuantidadeEstoqueLessThan(limite);
    }
}