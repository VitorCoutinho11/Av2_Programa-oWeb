package com.senac.av2.projetoAciclo2VitorCoutinho.controller;

import com.senac.av2.projetoAciclo2VitorCoutinho.dto.DadosDivisao;
import com.senac.av2.projetoAciclo2VitorCoutinho.service.ProdutorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DivisaoController {
    private final ProdutorService produtorService;

    public DivisaoController(ProdutorService produtorService) {
        this.produtorService = produtorService;
    }

    /**
     * Endpoint para enviar uma tarefa de divisão.
     * Recebe um JSON no corpo da requisição (POST).
     * Exemplo de BODY: {"dividendo": 100, "divisor": 0}
     */
    @PostMapping("/divisao/enviar")
    public ResponseEntity<String> enviarTarefa(@RequestBody DadosDivisao dados) {
        if (dados.getDivisor() == 0 && dados.getDividendo() == 0) {
            return ResponseEntity.badRequest().body("Operação indefinida (0/0) não permitida.");
        }

        produtorService.enviarDivisao(dados);

        return ResponseEntity.ok("Tarefa de divisão enviada para a fila com sucesso!");
    }
}
