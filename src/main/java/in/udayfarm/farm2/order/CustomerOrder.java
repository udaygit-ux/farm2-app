package in.udayfarm.farm2.order;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;
@Entity @Table(name="customer_orders") public class CustomerOrder{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="client_reference",nullable=false,unique=true) private UUID clientReference;
 @Column(name="customer_name",nullable=false,length=120) private String customerName;
 @Column(nullable=false,length=16) private String phone;
 @Column(name="fulfillment_method",nullable=false,length=30) private String fulfillmentMethod;
 @Column(name="delivery_address",length=500) private String deliveryAddress;
 @Column(name="items_total",nullable=false,precision=12,scale=2) private BigDecimal itemsTotal;
 @Column(name="delivery_fee",nullable=false,precision=12,scale=2) private BigDecimal deliveryFee;
 @Column(name="total_amount",nullable=false,precision=12,scale=2) private BigDecimal totalAmount;
 @Column(name="created_at",nullable=false) private Instant createdAt;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
 protected CustomerOrder(){}
 public CustomerOrder(UUID ref,String name,String phone,String method,String addr,BigDecimal sub,BigDecimal fee,BigDecimal total){clientReference=ref;customerName=name;this.phone=phone;fulfillmentMethod=method;deliveryAddress=addr;itemsTotal=sub;deliveryFee=fee;totalAmount=total;}
 public void addItem(OrderItem item){items.add(item);item.setOrder(this);}
 @PrePersist void beforeInsert(){if(createdAt==null)createdAt=Instant.now();}
 public Long getId(){return id;} public BigDecimal getItemsTotal(){return itemsTotal;} public BigDecimal getDeliveryFee(){return deliveryFee;} public BigDecimal getTotalAmount(){return totalAmount;} public Instant getCreatedAt(){return createdAt;}
}