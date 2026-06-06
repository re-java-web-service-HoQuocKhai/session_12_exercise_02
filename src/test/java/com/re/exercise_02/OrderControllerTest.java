package com.re.exercise_02;

import com.re.exercise_02.model.Course;
import com.re.exercise_02.service.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class) // Chỉ load riêng tầng Controller để test cho nhẹ
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc; // Công cụ dùng để giả lập gửi request HTTP (GET, POST...)

    @MockBean
    private OrderService orderService; // Làm giả Service để không đụng vào data thật

    private Order sampleOrder;

    @BeforeEach
    void setUp() {
        sampleOrder = new Order(1L, "Nguyen Van A", 500000.0, "PENDING");
    }

    // Test API lấy danh sách Order
    @Test
    void testGetAllOrders_ShouldReturn200() throws Exception {
        Mockito.when(orderService.getAllOrders()).thenReturn(Arrays.asList(sampleOrder));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk()) // Kỳ vọng HTTP 200
                .andExpect(jsonPath("$[0].customerName").value("Nguyen Van A"))
                .andExpect(jsonPath("$.size()").value(1));
    }

    // Test API lấy Order theo ID (Trường hợp tìm thấy)
    @Test
    void testGetOrderById_WhenFound_ShouldReturn200() throws Exception {
        Mockito.when(orderService.getOrderById(1L)).thenReturn(Optional.of(sampleOrder));

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.totalPrice").value(500000.0));
    }

    // Test API lấy Order theo ID (Trường hợp KHÔNG tìm thấy)
    @Test
    void testGetOrderById_WhenNotFound_ShouldReturn404() throws Exception {
        Mockito.when(orderService.getOrderById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/orders/999"))
                .andExpect(status().isNotFound()); // Kỳ vọng HTTP 404
    }

    // Test API tạo mới Order
    @Test
    void testCreateOrder_ShouldReturn201() throws Exception {
        Mockito.when(orderService.createOrder(any(Order.class))).thenReturn(sampleOrder);

        // Chuỗi JSON gửi lên
        String requestBody = "{\"customerName\": \"Nguyen Van A\", \"totalPrice\": 500000.0, \"status\": \"PENDING\"}";

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated()) // Kỳ vọng HTTP 201 Created
                .andExpect(jsonPath("$.customerName").value("Nguyen Van A"));
    }
}