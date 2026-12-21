
public class Task4_StackQueue {

    // Stack implementation using array
    static class Stack {
        int[] arr = new int[5];
        int top = -1;

        void push(int value) {
            if (top == arr.length - 1) {
                System.out.println("Stack is full");
            } else {
                arr[++top] = value;
                System.out.println(value + " added to Stack");
            }
        }

        void pop() {
            if (top == -1) {
                System.out.println("Stack is empty");
            } else {
                System.out.println(arr[top--] + " removed from Stack");
            }
        }

        void display() {
            System.out.print("Stack: ");
            for (int i = top; i >= 0; i--) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    // Queue implementation using array
    static class Queue {
        int[] arr = new int[5];
        int front = 0;
        int rear = -1;

        void enqueue(int value) {
            if (rear == arr.length - 1) {
                System.out.println("Queue is full");
            } else {
                arr[++rear] = value;
                System.out.println(value + " added to Queue");
            }
        }

        void dequeue() {
            if (front > rear) {
                System.out.println("Queue is empty");
            } else {
                System.out.println(arr[front++] + " removed from Queue");
            }
        }

        void display() {
            System.out.print("Queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Stack stack = new Stack();

        System.out.println("STACK OPERATIONS");
        stack.push(101);
        stack.push(102);
        stack.push(103);
        stack.display();
        stack.pop();
        stack.display();

        Queue queue = new Queue();

        System.out.println("\nQUEUE OPERATIONS");
        queue.enqueue(201);
        queue.enqueue(202);
        queue.enqueue(203);
        queue.display();
        queue.dequeue();
        queue.display();
    }
}
