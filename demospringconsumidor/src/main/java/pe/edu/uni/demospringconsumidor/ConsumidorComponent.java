package pe.edu.uni.demospringconsumidor;

import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component 
public class ConsumidorComponent {

    @JmsListener(destination = "cola.demo", containerFactory = "queueListenerFactory")
    public void recibirMensajeDeCola(String mensaje) {
        System.out.println("Mensaje recibido de cola: "+mensaje);
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        System.out.println("Recibido: "+map);
    }

    // Escucha en modo Publish/Subscribe (Multicast)
    @JmsListener(destination = "topic.demo", containerFactory = "topicListenerFactory")
    public void recibirDeTopic(String mensaje) {
        System.out.println("Mensaje recibido de topic: "+mensaje);
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        System.out.println("Recibido: "+map);
    }
}
