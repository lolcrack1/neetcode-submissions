class LinkedList {

    private class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private Node head, tail;
    private int size;

    public LinkedList() {
        head = tail = null;
        size = 0;
    }

    public int get(int i) {
        if (i < 0 || i >= size) return -1;

        Node temp = head;
        for (int idx = 0; idx < i; idx++) {
            temp = temp.next;
        }
        return temp.val;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void insertTail(int val) {
        Node newNode = new Node(val);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public boolean remove(int i) {
        if (i < 0 || i >= size) return false;

        if (i == 0) {
            head = head.next;
            if (head == null) tail = null;
            size--;
            return true;
        }

        Node temp = head;
        for (int idx = 0; idx < i - 1; idx++) {
            temp = temp.next;
        }

        Node deleteNode = temp.next;
        temp.next = deleteNode.next;

        if (deleteNode == tail) {
            tail = temp;
        }

        size--;
        return true;
    }

    public List<Integer> getValues() {
        List<Integer> result = new ArrayList<>();

        Node temp = head;
        while (temp != null) {
            result.add(temp.val);
            temp = temp.next;
        }

        return result;
    }
}