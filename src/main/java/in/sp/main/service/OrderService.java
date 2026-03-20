package in.sp.main.service;

import in.sp.main.dto.OrderDTO;
import in.sp.main.entity.Order;
import java.util.List;

public interface OrderService {
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    Order placeOrder(OrderDTO dto);
    Order updateOrderStatus(Long id, Order.OrderStatus status);
    void deleteOrder(Long id);
    long countByStatus(Order.OrderStatus status);
}
