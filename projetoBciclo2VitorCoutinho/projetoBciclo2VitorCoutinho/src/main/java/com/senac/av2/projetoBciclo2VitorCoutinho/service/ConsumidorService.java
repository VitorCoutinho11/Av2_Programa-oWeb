package com.senac.av2.projetoBciclo2VitorCoutinho.service;

import com.senac.av2.projetoBciclo2VitorCoutinho.dto.DadosDivisao;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumidorService {
    /**
     * Escuta a fila e processa a mensagem.
     * @param dados O objeto desserializado do corpo da mensagem.
     */
    @RabbitListener(queues = "provac2VitorCoutinho")
    public void processarDivisao(DadosDivisao dados) {

        double dividendo = dados.getDividendo();
        double divisor = dados.getDivisor();

        System.out.printf("\n [x] Tarefa Recebida: %.2f / %.2f%n", dividendo, divisor);

        // Lógica de Negócio Principal: Tratamento de Divisão por Zero
        if (divisor == 0) {
            String erro = " **ERRO** :: Divisão por zero não é permitida.";
            System.err.println(erro);
            // O Spring AMQP irá ACK (reconhecer) esta mensagem,
            // pois ela foi tratada sem lançar exceção.

        } else {
            // Execução da Divisão
            double resultado = dividendo / divisor;
            System.out.printf(" [✓] Processado com sucesso. Resultado: %.4f%n", resultado);
        }
    }
}
