package com.session14.bai2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai2Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai2Application.class, args);
    }
}

//Phần 2
public void cancelOrder(Long orderId) {
    Session session = HibernateUtils.getSessionFactory().openSession();
    Transaction tx = null;

    try {
        tx = session.beginTransaction();

        Order order = session.get(Order.class, orderId);
        if (order == null) {
            throw new RuntimeException("Đơn hàng không tồn tại!");
        }

        order.setStatus("CANCELLED");
        session.update(order);

        Product product = session.get(Product.class, order.getProductId());

        if (product == null) {
            throw new RuntimeException("Sản phẩm không tồn tại!");
        }

        product.setStock(product.getStock() + order.getQuantity());
        session.update(product);

        tx.commit();

    } catch (Exception e) {
        System.out.println("Lỗi: " + e.getMessage());

        if (tx != null) {
            tx.rollback();
        }

    } finally {
        session.close();
    }
}