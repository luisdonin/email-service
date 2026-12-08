package br.edu.utfpr.email.messaging;

import br.edu.utfpr.email.config.RabbitConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    private static final Logger log = LoggerFactory.getLogger(EmailConsumer.class);

    private final ObjectMapper objectMapper;

    public EmailConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = RabbitConfig.FILA_EMAIL)
    public void receber(String mensagem) {
        try {
            JsonNode email = objectMapper.readTree(mensagem);
            log.info("[EMAIL] tipo={} compra={} mensagem={}",
                    email.path("tipo").asText("INDEFINIDO"),
                    email.path("compraId").asText("-"),
                    email.path("mensagem").asText(""));
        } catch (Exception e) {
            log.error("Erro ao processar mensagem de e-mail", e);
            throw new IllegalStateException(e);
        }
    }
}
