package in.sp.main.repository;

import in.sp.main.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByOrderByOrderDateDesc();

    List<Order> findByStatus(Order.OrderStatus status);

    long countByStatus(Order.OrderStatus status);
}
