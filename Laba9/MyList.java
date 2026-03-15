package laba9;

class Node {
    public int value;
    public Node next;

    Node(int value, Node next) {
        this.value = value;
        this.next = next;
    }
}

public class MyList {
    private Node head = null;

    // 8.1 - 8.2 Создание списка
    public void createLast(int[] vals) {
        if (vals.length == 0) return;
        head = new Node(vals[0], null);
        Node tail = head;
        for (int i = 1; i < vals.length; i++) {
            tail.next = new Node(vals[i], null);
            tail = tail.next;
        }
    }

    // 8.3 Вывод списка
    public String toString() {
        StringBuilder res = new StringBuilder();
        Node ref = head;
        while (ref != null) {
            res.append(ref.value).append(" -> ");
            ref = ref.next;
        }
        return res.append("null").toString();
    }

    // 8.4 - 8.6 Добавление элементов
    public void addFirst(int val) { head = new Node(val, head); }

    public void addLast(int val) {
        if (head == null) { addFirst(val); return; }
        Node ref = head;
        while (ref.next != null) ref = ref.next;
        ref.next = new Node(val, null);
    }

    public void insert(int val, int index) {
        if (index == 0) { addFirst(val); return; }
        Node ref = head;
        for (int i = 0; i < index - 1 && ref.next != null; i++) ref = ref.next;
        ref.next = new Node(val, ref.next);
    }

    // 8.7 - 8.9 Удаление
    public void removeFirst() { if (head != null) head = head.next; }

    public void removeLast() {
        if (head == null || head.next == null) { head = null; return; }
        Node ref = head;
        while (ref.next.next != null) ref = ref.next;
        ref.next = null;
    }

    public static void main(String[] args) {
        MyList list = new MyList();
        list.createLast(new int[]{10, 20, 30});
        System.out.println("Старт: " + list.toString());
        list.addFirst(5);
        list.insert(25, 3);
        System.out.println("После вставок: " + list.toString());
        list.removeLast();
        System.out.println("Итог: " + list.toString());
    }
}