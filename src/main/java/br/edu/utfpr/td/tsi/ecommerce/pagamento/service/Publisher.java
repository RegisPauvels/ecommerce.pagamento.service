package br.edu.utfpr.td.tsi.ecommerce.pagamento.service;


import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import br.edu.utfpr.td.tsi.ecommerce.pagamento.service.modelo.PedidoProcessamentoPagamento;

@Component
public class Publisher {

	@Autowired
	private RabbitTemplate rabbitTemplate;
	
	private Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

	public void mandarEmail(String msg) {
		rabbitTemplate.convertAndSend("fila.email", msg);
	}
	
	public void atualizarEstoque(PedidoProcessamentoPagamento pagamento) {
		rabbitTemplate.convertAndSend("fila.estoque", gson.toJson(pagamento));
	}
	
	public void emitirNotaFiscal(PedidoProcessamentoPagamento pagamento) {
		rabbitTemplate.convertAndSend("fila.fiscal", gson.toJson(pagamento));
	}
	
	public void entregar(PedidoProcessamentoPagamento pagamento) {
		rabbitTemplate.convertAndSend("fila.entrega", gson.toJson(pagamento));
	}
}


