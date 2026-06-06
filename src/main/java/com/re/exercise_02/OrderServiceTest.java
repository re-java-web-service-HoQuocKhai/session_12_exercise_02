package com.re.exercise_02;

import com.example.ordermanagement.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    // Nếu Service của bạn gọi đến OrderRepository, bạn thêm @Mock OrderRepository vào đây
    // Ở đây mình giả định bạn dùng ArrayList trong Service như các bài trước
    @InjectMocks
    private OrderService orderService;

    private Order sampleOrder;

    @BeforeEach
    void setUp() {
        // Tạo dữ liệu mẫu trước mỗi lần chạy test
        sampleOrder = new Order(1L, "Nguyen Van A", 500000.0, "PENDING");
    }

    @Test
    void testCreateOrder_ShouldReturnCreatedOrder() {
        Order newOrder = new Order(null, "Tran B", 200000.0, "COMPLETED");

        Order savedOrder = orderService.createOrder(newOrder);

        assertThat(savedOrder).isNotNull();
        assertThat(savedOrder.getId()).isNotNull();
        assertThat(savedOrder.getCustomerName()).isEqualTo("Tran B");
    }

    @Test
    void testGetOrderById_WhenExists_ShouldReturnOrder() {
        orderService.createOrder(sampleOrder); // Thêm data vào

        Optional<Order> foundOrder = orderService.getOrderById(1L);

        assertThat(foundOrder).isPresent();
        assertThat(foundOrder.get().getCustomerName()).isEqualTo("Nguyen Van A");
    }

    @Test
    void testGetOrderById_WhenNotExists_ShouldReturnEmpty() {
        Optional<Order> foundOrder = orderService.getOrderById(999L);
        assertThat(foundOrder).isEmpty();
    }
}