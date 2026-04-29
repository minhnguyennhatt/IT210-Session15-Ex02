package com.session15ex02.repository;

import com.session15ex02.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Thêm @Modifying để báo đây là lệnh DML (Update/Delete)
    // Ràng buộc thêm: Chỉ hủy nếu đơn hàng CHƯA được giao (status != 'DELIVERED')
    @Modifying
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId AND o.status != 'DELIVERED'")
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}
