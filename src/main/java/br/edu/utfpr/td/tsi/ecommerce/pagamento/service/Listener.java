package br.edu.utfpr.td.tsi.ecommerce.pagamento.service;

import com.google.gson.Gson;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import br.edu.utfpr.td.tsi.ecommerce.pagamento.service.modelo.PedidoProcessamentoPagamento;

import java.io.IOException;

@Component
public class Listener {

    private final Publisher publisher;

    public Listener(Publisher publisher) {
        this.publisher = publisher;
    }

    @RabbitListener(queues = "fila.pagamento", ackMode = "MANUAL")
    public void listen(Message message, Channel channel) throws IOException {
        String in = new String(message.getBody());
        PedidoProcessamentoPagamento pedido = new Gson().fromJson(in, PedidoProcessamentoPagamento.class);
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        try {
            // Condição de pagamento recusado
            if ("123456".equals(pedido.getNumeroCartaoCredito())) {
                System.out.println("Pagamento recusado, enviando para DLQ: " + in);
                channel.basicReject(deliveryTag, false); // envia direto para DLQ
                return;
            }

            // Processamento normal
            publisher.mandarEmail("Pagamento aprovado");
            publisher.atualizarEstoque(pedido);
            publisher.emitirNotaFiscal(pedido);
            publisher.entregar(pedido);

            channel.basicAck(deliveryTag, false); // confirma sucesso

        } catch (Exception e) {
            System.out.println("Erro ao processar pagamento, enviando para DLQ: " + e.getMessage());
            channel.basicReject(deliveryTag, false); // envia direto para DLQ
        }
    }
}
