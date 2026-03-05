package br.com.murillo.forumhub.topico;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<?> cadastrar(@RequestBody @Valid DadosCadastroTopico dados) {

        if (repository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem())) {
            return ResponseEntity.badRequest().body("Tópico duplicado (mesmo título e mensagem).");
        }

        Topico topico = new Topico(dados.titulo(), dados.mensagem(), dados.autor(), dados.curso());
        repository.save(topico);

        return ResponseEntity.ok("Tópico cadastrado com sucesso!");
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemTopico>> listar() {

        var lista = repository.findAll()
                .stream()
                .map(DadosListagemTopico::new)
                .toList();

        return ResponseEntity.ok(lista);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> detalhar(@PathVariable Long id) {

        var optional = repository.findById(id);

        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }

        var topico = optional.get();
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico)); // 200 + JSON
    }
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<?> atualizar(@PathVariable Long id,
                                       @RequestBody @Valid DadosAtualizacaoTopico dados) {

        var optional = repository.findById(id);

        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }

        // regra de duplicidade (mesmo titulo + mensagem), ignorando o próprio id
        if (repository.existsByTituloAndMensagemAndIdNot(dados.titulo(), dados.mensagem(), id)) {
            return ResponseEntity.badRequest().body("Tópico duplicado (mesmo título e mensagem).");
        }

        var topico = optional.get();

        // atualizar campos
        topico.atualizar(dados);

        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> excluir(@PathVariable Long id) {

        var optional = repository.findById(id);

        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build(); // 204
    }
}