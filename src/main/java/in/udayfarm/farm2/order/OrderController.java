package in.udayfarm.farm2.order;
import jakarta.validation.Valid;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/orders") public class OrderController{
 private final OrderService service;public OrderController(OrderService service){this.service=service;}
 @PostMapping public ResponseEntity<CreateOrderResponse> create(@Valid @RequestBody CreateOrderRequest r){return ResponseEntity.ok(CreateOrderResponse.from(service.create(r)));}
}