package ma.enset.order.service;

import ma.enset.order.entity.CustomerOrder;
import ma.enset.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<CustomerOrder> getAllOrders() {
        return repository.findAll();
    }

    public CustomerOrder getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    public CustomerOrder createOrder(CustomerOrder order) {
        order.setStatus("PENDING");
        return repository.save(order);
    }

    public CustomerOrder updateOrderStatus(Long id, String status) {
        CustomerOrder order = getOrderById(id);
        order.setStatus(status);
        return repository.save(order);
    }

    public void deleteOrder(Long id) {
        repository.delete(getOrderById(id));
    }
}