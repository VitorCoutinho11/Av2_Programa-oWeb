package com.senac.av2.projetoBciclo2VitorCoutinho.configuration;

import jakarta.annotation.PostConstruct;
import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MQConfig {

    @Autowired
    private AmqpAdmin amqpAdmin;

    private Queue queue;

    // Método não utilizado no código original, mantido para coerência com seu envio.
    private Queue queue (String queueName){
        return new Queue(queueName, true, false, false);
    }

    private DirectExchange createDirectExchange(){
        // Mantido o nome original do Exchange.
        return new DirectExchange("ecommercermq");
    }

    @PostConstruct
    private void Create (){
        // 💡 MUDANÇA AQUI: A fila agora é 'provac2VitorCoutinho'
        this.queue = new Queue("provac2VitorCoutinho");

        // Create the direct exchange
        DirectExchange directExchange = createDirectExchange();

        // Create the binding
        Binding binding = new Binding(
                queue.getName(),
                Binding.DestinationType.QUEUE,
                directExchange.getName(),
                queue.getName(),
                null
        );

        // Declaração dos recursos no RabbitMQ
        amqpAdmin.declareQueue(queue);
        amqpAdmin.declareExchange(directExchange);
        amqpAdmin.declareBinding(binding);
    }
}