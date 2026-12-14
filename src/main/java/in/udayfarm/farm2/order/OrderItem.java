package in.udayfarm.farm2.order;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="order_items") public class OrderItem{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="order_id",nullable=false) private CustomerOrder order;
 @Column(name="product_name",nullable=false,length=100) private String productName;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal quantity;
 @Column(nullable=false,length=10) private String unit;
 @Column(name="unit_price",nullable=false,precision=10,scale=2) private BigDecimal unitPrice;
 @Column(name="line_total",nullable=false,precision=12,scale=2) private BigDecimal lineTotal;
 protected OrderItem(){}
 public OrderItem(String name,BigDecimal qty,String unit,BigDecimal price,BigDecimal total){productName=name;quantity=qty;this.unit=unit;unitPrice=price;lineTotal=total;}
 void setOrder(CustomerOrder o){order=o;}
}