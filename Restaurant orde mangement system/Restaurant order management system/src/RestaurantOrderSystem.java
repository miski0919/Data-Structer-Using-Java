import java.util.Scanner;

class Order {
    private int orderId;
    private String customerName;
    private String foodName;
    private double price;

    //constructor
    public Order(int orderId, String customerName, String foodName, double price) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodName = foodName;
        this.price = price;
    }

    //getter
    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getFoodName() { return foodName; }
    public double getPrice() { return price; }

    public String toString() {
        return orderId + " | " + customerName + " | " + foodName + " | $" + price;
    }
}

class Node {
    Order data;
    Node next;

    public Node(Order data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedQueue {
    private Node front, rear;
    private int size;

    public boolean isEmpty() { return front == null; }

    //enqueue
    public void enqueue(Order order) {
        Node newNode = new Node(order);
        if (isEmpty()) front = rear = newNode;
        else { rear.next = newNode; rear = newNode; }
        size++;
    }
   //dequeue
    public Order dequeue() {
        if (isEmpty()) return null;
        Order o = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return o;
    }

    public Order peekFirst() { return isEmpty() ? null : front.data; }
    public Order peekLast()  { return isEmpty() ? null : rear.data; }

    public void displayAll() {
        if (isEmpty()) { System.out.println("No pending orders."); return; }
        Node cur = front;
        while (cur != null) {
            System.out.println(cur.data);
            cur = cur.next;
        }
    }

    public int count() { return size; }
    public void clear() { front = rear = null; size = 0; }
}

public class RestaurantOrderSystem {
    public static void main(String[] args) {
    }
}