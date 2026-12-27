class LinkedList {

    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    public int get(int index) {

        if (index < 0 || index >= size) {
            return -1;
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.val;
    }

    public void insertHead(int val) {

        Node newNode = new Node(val);

        newNode.next = head;

        head = newNode;

        size++;
    }

    public void insertTail(int val) {

        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            size++;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;

        size++;
    }

    public boolean remove(int index) {

        if (index < 0 || index >= size) {
            return false;
        }

        // removing head
        if (index == 0) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        current.next = current.next.next;

        size--;

        return true;
    }

    public String getValues() {

        int[] result = new int[size];

        Node current = head;

        int i = 0;

        while (current != null && i < size) {
            result[i] = current.val;
            current = current.next;
            i++;
        }

        return  Arrays.toString(result);
    }
}