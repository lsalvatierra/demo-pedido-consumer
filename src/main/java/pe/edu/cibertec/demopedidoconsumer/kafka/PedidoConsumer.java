package pe.edu.cibertec.demopedidoconsumer.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.edu.cibertec.demopedidoconsumer.dto.PedidoCreadoEvent;

@Component
public class PedidoConsumer {

    @KafkaListener(
            topics = "pedidos-creados",
            groupId = "pedidos-despacho-group"
    )
    public void consumir(PedidoCreadoEvent event) {
        System.out.println("====================================");
        System.out.println("Evento recibido desde Kafka");
        System.out.println("Pedido ID: " + event.pedidoId());
        System.out.println("Cliente: " + event.cliente());
        System.out.println("Total: " + event.total());
        System.out.println("Fecha: " + event.fechaCreacion());
        System.out.println("Acción: Preparando despacho del pedido");
        System.out.println("====================================");
    }
}
