package com.senac.av2.projetoAciclo2VitorCoutinho.service;

import com.senac.av2.projetoAciclo2VitorCoutinho.dto.DadosDivisao;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ProdutorService {
    private final RabbitTemplate rabbitTemplate;

    @Value("provac2VitorCoutinho")
    private String queueName; // Nome da fila do application.properties

    public ProdutorService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Converte o DTO e envia a mensagem para a fila do RabbitMQ.
     * @param dados O objeto DadosDivisao com dividendo e divisor.
     */
    public void enviarDivisao(DadosDivisao dados) {
        // Envia o objeto para a fila. O Spring lida com a serialização para JSON.
        rabbitTemplate.convertAndSend(queueName, dados);
        System.out.printf(" [x] Enviado para a fila: %.2f / %.2f%n", dados.getDividendo(), dados.getDivisor());
    }
}
