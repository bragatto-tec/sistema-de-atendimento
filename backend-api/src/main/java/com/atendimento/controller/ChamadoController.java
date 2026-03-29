package com.atendimento.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.atendimento.model.Chamado;
import com.atendimento.service.CentralAtendimentoService;

@RestController
@RequestMapping("/chamados")
@CrossOrigin(origins = "*")
public class ChamadoController {

    private final CentralAtendimentoService service = new CentralAtendimentoService();

    @PostMapping("/criar")
    public ResponseEntity<?> criarChamado(@RequestBody Map<String, Object> request) {
        try {
            int id = Integer.parseInt(request.get("id").toString());
            String bairro = request.get("bairro").toString();
            String descricao = request.get("descricao").toString();
            int nivelUrgencia = Integer.parseInt(request.get("nivelUrgencia").toString());

            String resultado = service.cadastrarChamado(id, bairro, descricao, nivelUrgencia);
            Map<String, Object> response = new HashMap<>();
            response.put("mensagem", resultado);
            response.put("sucesso", resultado.startsWith("Sucesso"));
            return ResponseEntity.ok(response);
        } catch (NumberFormatException | NullPointerException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/abertos")
    public ResponseEntity<?> obterChamadosAbertos() {
        ArrayList<Chamado> chamados = service.obterChamadosAbertos();
        return ResponseEntity.ok(Map.of("chamados", chamados, "total", chamados.size()));
    }

    @GetMapping("/ativos")
    public ResponseEntity<?> obterAtendimentosAtivos() {
        ArrayList<Chamado> chamados = service.obterAtendimentosAtivos();
        return ResponseEntity.ok(Map.of("chamados", chamados, "total", chamados.size()));
    }

    @GetMapping("/historico")
    public ResponseEntity<?> obterHistorico() {
        ArrayList<Chamado> chamados = service.obterHistoricoCompleto();
        return ResponseEntity.ok(Map.of("chamados", chamados, "total", chamados.size()));
    }

    @GetMapping("/por-nivel/{nivel}")
    public ResponseEntity<?> obterChamadosPorNivel(@PathVariable int nivel) {
        if (nivel < 1 || nivel > 5) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Nivel invalido"));
        }
        ArrayList<Chamado> chamados = service.obterChamadosPorNivel(nivel);
        return ResponseEntity.ok(Map.of("chamados", chamados, "total", chamados.size()));
    }

    @PostMapping("/realizar-atendimento")
    public ResponseEntity<?> realizarAtendimento() {
        String resultado = service.realizarAtendimento();
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", resultado);
        response.put("sucesso", resultado.startsWith("Sucesso"));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/concluir/{indice}")
    public ResponseEntity<?> concluirAtendimento(@PathVariable int indice) {
        String resultado = service.concluirAtendimento(indice);
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", resultado);
        response.put("sucesso", resultado.startsWith("Sucesso"));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/estatisticas")
    public ResponseEntity<?> obterEstatisticas() {
        CentralAtendimentoService.EstatisticaNivm stats = service.obterEstatisticaNiveis();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/ranking-bairros")
    public ResponseEntity<?> rankearBairros() {
        ArrayList<CentralAtendimentoService.RankingBairro> ranking = service.rankearBairros();
        return ResponseEntity.ok(Map.of("ranking", ranking, "total", ranking.size()));
    }

    @PostMapping("/simular")
    public ResponseEntity<?> simularCadastro() {
        service.simularCadastro();
        return ResponseEntity.ok(Map.of("mensagem", "Simulação concluida. 10 chamados inseridos!"));
    }
}
