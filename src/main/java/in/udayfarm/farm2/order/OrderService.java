package in.udayfarm.farm2.order;
import java.math.*;import java.util.*;import org.springframework.http.HttpStatus;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import org.springframework.web.server.ResponseStatusException;
@Service public class OrderService{
 private static final BigDecimal DELIVERY=new BigDecimal("50.00");
 private static final Map<String,BigDecimal> PRICES=Map.ofEntries(
 Map.entry("Foxtail Millet",new BigDecimal("85.00")),Map.entry("Finger Millet",new BigDecimal("70.00")),Map.entry("Pearl Millet",new BigDecimal("55.00")),Map.entry("Little Millet",new BigDecimal("95.00")),Map.entry("Barnyard Millet",new BigDecimal("90.00")),Map.entry("Sorghum",new BigDecimal("60.00")),Map.entry("Pigeon Pea",new BigDecimal("140.00")),Map.entry("Green Gram",new BigDecimal("120.00")),Map.entry("Red Lentil",new BigDecimal("100.00")),Map.entry("Black Gram",new BigDecimal("130.00")));
 private final OrderRepository orders;public OrderService(OrderRepository orders){this.orders=orders;}
 @Transactional public CustomerOrder create(CreateOrderRequest r){
  var old=orders.findByClientReference(r.clientReference());if(old.isPresent())return old.get();
  boolean d="Home delivery".equals(r.fulfillmentMethod()),p="Pick up from the farm".equals(r.fulfillmentMethod());
  if(!d&&!p)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Choose pickup or home delivery.");
  if(d&&(r.deliveryAddress()==null||r.deliveryAddress().isBlank()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Delivery address is required.");
  Set<String> seen=new HashSet<>();BigDecimal sub=BigDecimal.ZERO.setScale(2);var lines=new ArrayList<OrderItem>();
  for(var x:r.items()){BigDecimal price=PRICES.get(x.productName());
   if(price==null||!seen.add(x.productName()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"An order item is invalid.");
   if(x.quantity().signum()<=0||x.quantity().compareTo(new BigDecimal("10000"))>0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantity must be between 0 and 10000 kg.");
   BigDecimal line=x.quantity().multiply(price).setScale(2,RoundingMode.HALF_UP);sub=sub.add(line);lines.add(new OrderItem(x.productName(),x.quantity().setScale(2,RoundingMode.HALF_UP),"kg",price,line));
  }
  BigDecimal fee=d?DELIVERY:BigDecimal.ZERO.setScale(2);CustomerOrder o=new CustomerOrder(r.clientReference(),r.customerName().trim(),r.phone(),r.fulfillmentMethod(),d?r.deliveryAddress().trim():null,sub,fee,sub.add(fee).setScale(2,RoundingMode.HALF_UP));
  lines.forEach(o::addItem);return orders.save(o);
 }
}