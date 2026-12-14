package in.udayfarm.farm2.order;
import java.util.Optional;import java.util.UUID;import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long>{Optional<CustomerOrder> findByClientReference(UUID ref);}