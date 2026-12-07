
package com.warehouse.ds;

import java.util.ArrayList;
import java.util.List;

import com.warehouse.entity.Order;

public class OrderBST {

    private OrderNode root;

    static class OrderNode {
        Order data;
        OrderNode left;
        OrderNode right;

        OrderNode(Order data) {
            this.data = data;
        }
    }
    public void insert(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, Order order) {

        if (current == null) {
            return new OrderNode(order);
        }

        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else {
            // Equal and higher priorities go to the right
            current.right = insertRecursive(current.right, order);
        }

        return current;
    }

    public List<Order> inorderTraversal() {
        List<Order> result = new ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(OrderNode node, List<Order> result) {

        if (node == null) {
            return;
        }

        inorderRecursive(node.left, result);
        result.add(node.data);
        inorderRecursive(node.right, result);
    }

    public List<Order> inorder() {
        return inorderTraversal();
    }

    public Order findHighest() {

        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.data;
    }

    public Order findLowest() {

        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.data;
    }
}
