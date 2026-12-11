package br.edu.ifpi.projeto.controller;

import br.edu.ifpi.projeto.model.Medicamento;
import br.edu.ifpi.projeto.service.MedicamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService service;

    public MedicamentoController(MedicamentoService service) {
        this.service = service;
    }

    // RF01 - POST /medicamentos -> 201
    @PostMapping
    public ResponseEntity<Medicamento> cadastrar(@RequestBody Medicamento medicamento) {
        Medicamento salvo = service.cadastrar(medicamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // RF02 - GET /medicamentos -> 200
    @GetMapping
    public List<Medicamento> listar() {
        return service.listar();
    }

    // RF03 - GET /medicamentos/{id} -> 200 ou 404
    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // RF04 - PUT /medicamentos/{id} -> 200 ou 404
    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> atualizar(@PathVariable Long id,
                                                 @RequestBody Medicamento medicamento) {
        return service.atualizar(id, medicamento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // RF05 - DELETE /medicamentos/{id} -> 204 ou 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (service.excluir(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // RF06 - GET /medicamentos/busca?nome=dipirona
    @GetMapping("/busca")
    public List<Medicamento> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }

    // RF06 - GET /medicamentos/estoque-baixo?limite=10
    @GetMapping("/estoque-baixo")
    public List<Medicamento> estoqueBaixo(@RequestParam(defaultValue = "10") Integer limite) {
        return service.estoqueBaixo(limite);
    }
}
