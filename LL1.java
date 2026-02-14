public class LL1 {
    // display LInked List 
    public static void displayLL(Node head ){
        if (head == null) return ;
      
        System.out.print(head.data +"->");
        displayLL(head.next); 
       
    }
    
    // display reverse LL 
     public static void displayRLL(Node head ){
        if (head == null) return ;
       displayRLL (head.next);
        System.out.print(head.data +"->");
        
     }
    public static class Node {
        int data; // value
        Node next; // address
        Node(int data) {
            this.data = data;
        }

    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(7);
        Node d = new Node(10);
         Node e = new Node(11);
          Node f = new Node(12);
        a.next = b;
        b.next = c;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f ;
      displayLL(a);
        System.out.print("Null");
        System.out.println();
        displayRLL(a);
        System.out.print("Null");
    }
}
