package com.session15ex02.service;

import com.session15ex02.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Transactional // Bắt buộc phải có để thực thi lệnh Update
    public String cancelOrderAsAdmin(Long orderId) {

        // Bẫy dữ liệu 1: ID không hợp lệ (số âm hoặc null)
        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Mã đơn hàng không hợp lệ!");
        }

        // Thực thi lệnh update
        int updatedRows = orderRepository.cancelFraudulentOrder(orderId);

        // Bẫy dữ liệu 2: Đơn hàng không tồn tại hoặc đã giao (DELIVERED)
        // Nếu updatedRows = 0 nghĩa là không có dòng nào thỏa mãn điều kiện WHERE
        if (updatedRows == 0) {
            throw new IllegalStateException("Không thể hủy! Đơn hàng không tồn tại hoặc đã giao cho khách.");
        }

        return "Hủy đơn hàng khẩn cấp thành công!";
    }
}
