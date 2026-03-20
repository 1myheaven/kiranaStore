package in.sp.main.service.impl;

import in.sp.main.dto.OrderDTO;
import in.sp.main.entity.Order;
import in.sp.main.repository.OrderRepository;
import in.sp.main.service.FileUploadService;
import in.sp.main.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final FileUploadService fileUploadService;

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByOrderDateDesc();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Override
    @Transactional
    public Order placeOrder(OrderDTO dto) {
        Order order = new Order();
        order.setCustomerName(dto.getCustomerName());
        order.setPhoneNumber(dto.getPhoneNumber());
        order.setAddress(dto.getAddress());
        order.setItemName(dto.getItemName());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(Order.OrderStatus.PENDING);

        // Handle optional image upload
        if (dto.getItemImage() != null && !dto.getItemImage().isEmpty()) {
            String imagePath = fileUploadService.saveFile(dto.getItemImage(), "orders");
            order.setItemImagePath(imagePath);
        }

        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        if (status == Order.OrderStatus.COMPLETED) {
            order.setCompletedDate(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        fileUploadService.deleteFile(order.getItemImagePath());
        orderRepository.delete(order);
    }

    @Override
    public long countByStatus(Order.OrderStatus status) {
        return orderRepository.countByStatus(status);
    }
}
