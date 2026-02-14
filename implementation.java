public class implementation {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class Linkedlist {
        Node head = null;
        Node tail = null;
        int size = 0;

        // insertion of Node at end
        void insertAtend(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        // to display the linked list
        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + "->");
                temp = temp.next;
            }
            System.out.print("null");
        }

        // insert at head
        void insertAthead(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = tail = temp;

            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        // insert at index
        void insertAt(int idx, int val) {
            Node t = new Node(val);
            Node temp = head;
            if (idx == size) {
                insertAtend(val);
                return;
            } else if (idx == 0) {
                insertAthead(val);
                return;
            }
            for (int i = 1; i <= idx - 1; i++) {
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
        }

        // get element at index
        int getAt(int idx) {
            Node temp = head;
            if (idx < 0 || idx > size) {
                System.out.println("INDEX NOT FOUND!");
                return -1;
            }
            for (int i = 1; i <= idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }

        // delete at index
        void deleteAt(int idx) {
            Node temp = head;
            if (idx<0 || idx>=size){
                System.out.println("invalid Index");
            }
            if(idx== 1){
                head = head.next ;
            }
            for (int i = 2; i <= idx - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp;

        }
    }

    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.insertAtend(1);
        ll.insertAtend(2);
        ll.insertAtend(3);
        ll.insertAtend(4);
        ll.insertAtend(5);
        ll.insertAtend(22);
        ll.insertAthead(10);
        ll.insertAt(2, 15);
        ll.display();
        System.out.println();
        ll.deleteAt(8);
        ll.display();
        System.out.println();
        System.out.println("size =" + ll.size);
        System.out.println(ll.getAt(12));

    }

}
