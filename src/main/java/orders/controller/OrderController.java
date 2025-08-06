package orders.controller;

import orders.command.CreateOrderCommand;
import orders.entity.OrderEntity;
import orders.query.FindAllOrdersQuery;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public OrderController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }


    @PostMapping
    public CompletableFuture<String> createOrder(@RequestBody Map<String, String> body) {
        String orderId = UUID.randomUUID().toString();
        String product = body.get("product");
        return commandGateway.send(new CreateOrderCommand(orderId, product));
    }


    @GetMapping
    public CompletableFuture<List<OrderEntity>> getOrders() {
        return queryGateway.query(new FindAllOrdersQuery(), ResponseTypes.multipleInstancesOf(OrderEntity.class));
    }
}
