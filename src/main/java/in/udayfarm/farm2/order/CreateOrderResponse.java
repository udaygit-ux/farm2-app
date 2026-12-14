package in.udayfarm.farm2.order;
import java.math.BigDecimal;import java.time.Instant;
public record CreateOrderResponse(long orderId,BigDecimal itemsTotal,BigDecimal deliveryFee,BigDecimal total,Instant createdAt){
 static CreateOrderResponse from(CustomerOrder o){return new CreateOrderResponse(o.getId(),o.getItemsTotal(),o.getDeliveryFee(),o.getTotalAmount(),o.getCreatedAt());}
}