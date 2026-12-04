package com.oomph.model;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
    private final Queue<Order> pendingOrders = new LinkedList<>();

    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        pendingOrders.addLast(order);
    }

    public Order processNextOrder() {
        return pendingOrders.pollFirst();
    }

    public Order getNextOrder() {
        return pendingOrders.peekFirst();
    }

    public boolean isEmpty() {
        return pendingOrders.isEmpty();
    }

    public int getQueueSize() {
        return pendingOrders.size();
    }
}
