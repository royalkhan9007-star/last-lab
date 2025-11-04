package task4;

public class MyQueue {
    private int[] queue;
    private int front, rear, size, capacity;

    // Constructor
    public MyQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = -1;
        size = 0;
        rear = -1;
    }

    // enqueue() - Add element at rear
    public void enqueue(int value) {
        if (size == capacity) {
            System.out.println("Queue is full! Cannot enqueue " + value);
        } else {
            rear = (rear + 1) % capacity; // circular increment
            queue[rear] = value;
            if(rear == 0){
                front= 0;
            }
            size++;
            System.out.println(value + " enqueued to queue.");
        }
    }

    // dequeue() - Remove element from front
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue.");
            return -1;
        } else {
            int value = queue[front];
            front = (front + 1) % capacity;
            size--;
            return value;
        }
    }

    // peek() - View the front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        } else {
            return queue[front];
        }
    }

    // isEmpty() - Check if queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Display elements of queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
        } else {
            System.out.print("Queue elements: ");
            for (int i = 0; i < size; i++) {
                System.out.print(queue[(front + i) % capacity] + " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        MyQueue q = new MyQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        System.out.println("Front element is: " + q.peek());
        System.out.println("Dequeued: " + q.dequeue());
        q.display();

        System.out.println("Is queue empty? " + q.isEmpty());
    }
}
