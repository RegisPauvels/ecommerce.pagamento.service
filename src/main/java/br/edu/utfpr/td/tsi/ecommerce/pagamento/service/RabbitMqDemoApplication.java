package br.edu.utfpr.td.tsi.ecommerce.pagamento.service;

//import org.springframework.amqp.core.AmqpAdmin;
//import org.springframework.amqp.core.Queue;
//import org.springframework.amqp.core.QueueBuilder;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class RabbitMqDemoApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(RabbitMqDemoApplication.class, args);
    }

//    @Autowired
//    private AmqpAdmin amqpAdmin;
//
//    @PostConstruct
//    public void configurarFilas() {
//
//        //Fila principal de pagamento com DLQ
//        Queue filaPagamento = QueueBuilder.durable("fila.pagamento")
//                .withArgument("x-dead-letter-exchange", "") // exchange default
//               .withArgument("x-dead-letter-routing-key", "fila.pagamento.dlq")
//               .build();
//       amqpAdmin.declareQueue(filaPagamento);
//
//        // Fila DLQ
//        Queue filaPagamentoDLQ = QueueBuilder.durable("fila.pagamento.dlq").build();
//        amqpAdmin.declareQueue(filaPagamentoDLQ);
//
//        // Outras filas normais
//        amqpAdmin.declareQueue(new Queue("fila.estoque"));
//        amqpAdmin.declareQueue(new Queue("fila.entrega"));
//        amqpAdmin.declareQueue(new Queue("fila.fiscal"));
//        amqpAdmin.declareQueue(new Queue("fila.email"));
//    }
}
