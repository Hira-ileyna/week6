public class Queue {
    Node front;
    Node rear;
    int size;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }


    public void enqueue(int item) {
        Node newNode = new Node(item);
        if(rear == null) {
            front = rear = newNode;
        }else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;

    }

    public int dequeue() {
        if(front == null) {
            return -1;
        }
        int value = front.data;
        front = front.next;
        if(front == null) {
            rear = null;
        }
        size--;
        return value;
    }

    public static boolean areEqual(Queue q1, Queue q2) {
        if(q1.size != q2.size) {
            return false;
        }
        Node p1 = q1.front;
        Node p2 = q2.front;

        while(p1 != null && p2 != null) {
            if(p1.data != p2.data) {
                return false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
    }

}
