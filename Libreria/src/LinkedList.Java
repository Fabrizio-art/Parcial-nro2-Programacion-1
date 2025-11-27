public class LinkedList {

    private Node head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Object data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node aux = head;
            while (aux.getNext() != null) {
                aux = aux.getNext();
            }
            aux.setNext(newNode);
        }
        size++;
    }

    public boolean remove(Object data) {
        if (head == null)
            return false;

        if (head.getData().equals(data)) {
            head = head.getNext();
            size--;
            return true;
        }

        Node aux = head;
        while (aux.getNext() != null) {
            if (aux.getNext().getData().equals(data)) {
                aux.setNext(aux.getNext().getNext());
                size--;
                return true;
            }
            aux = aux.getNext();
        }
        return false;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) return null;

        Node aux = head;

        for (int i = 0; i < index; i++) {
            aux = aux.getNext();
        }

        return aux.getData();
    }

    public boolean contains(Object data) {
        Node aux = head;
        while (aux != null) {
            if (aux.getData().equals(data)) return true;
            aux = aux.getNext();
        }
        return false;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
