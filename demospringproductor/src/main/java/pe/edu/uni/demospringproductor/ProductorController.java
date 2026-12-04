package pe.edu.uni.demospringproductor;

import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ProductorController {
    @Autowired 
    JmsTemplate jmsTemplate;

    @Autowired
    @Qualifier("topicJmsTemplate")
    private JmsTemplate topicJmsTemplate; // Usa el configurado para Publish/Subscribe

    @PostMapping("/enviaracola")
    public Map<String, Object> enviarMensajeACola(@RequestBody Map<String, Object> entity) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);
        jmsTemplate.convertAndSend("cola.demo", json);
        System.out.println(">>> Mensaje enviado correctamente a Cola P2P");
        return entity;
    }

    @PostMapping("/enviaratopic")
    public Map<String, Object> enviarMensajeATopic(@RequestBody Map<String, Object> entity) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);
        topicJmsTemplate.convertAndSend("topic.demo", json);
        System.out.println(">>> Mensaje enviado correctamente a Topic Pub/Sub");
        return entity;
    }
    
}
