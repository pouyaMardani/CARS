package orders.aggregate;

import orders.command.CreateOrderCommand;
import orders.event.OrderCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;

    public OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        if (command.getProduct() == null || command.getProduct().isBlank()) {
            throw new IllegalArgumentException("Product cannot be empty");
        }
        /*try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getOrderId(),
                command.getProduct()
        ));
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getOrderId();
    }
}
