package orders.handler;

import orders.entity.OrderEntity;
import orders.event.OrderCreatedEvent;
import orders.query.FindAllOrdersQuery;
import orders.repository.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.context.ApplicationContextException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderProjection {

    private final OrderRepository repository;

    public OrderProjection(OrderRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {

        OrderEntity entity = new OrderEntity(event.getOrderId(), event.getProduct());
          try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (event.getProduct().equals("MAR")) {
            throw new ApplicationContextException("MAR RID");
        }
        repository.save(entity);
    }

    @QueryHandler
    public List<OrderEntity> handle(FindAllOrdersQuery query) {
        return repository.findAll();
    }
}
