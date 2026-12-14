package in.udayfarm.farm2.order;
import jakarta.validation.Valid;import jakarta.validation.constraints.*;import java.math.BigDecimal;import java.util.List;import java.util.UUID;
public record CreateOrderRequest(@NotNull UUID clientReference,@NotBlank @Size(max=120) String customerName,
 @NotBlank @Pattern(regexp="\\+91[6-9][0-9]{9}") String phone,@NotBlank String fulfillmentMethod,
 @Size(max=500) String deliveryAddress,@NotEmpty @Size(max=20) List<@Valid OrderLineRequest> items){
 public record OrderLineRequest(@NotBlank @Size(max=100) String productName,@NotNull BigDecimal quantity){}
}