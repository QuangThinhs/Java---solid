package service;

import model.Order;

public class OrderRepository {
    public void save(Order order) {
        System.out.println("Da luu don hang " + order.getOrderId() + " vao co so du lieu thanh cong.");
    }
}