import java.util.*;
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

class Main{
    static void printList(Node n){
        while(n!=null){
            System.out.print(n.data+" ");
            n = n.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int val = sc.nextInt();
        Node first = new Node(val);
        Node tail = first;
        for(int i=0; i<n-1; i++)
        {
            val = sc.nextInt();
            tail.next = new Node(val);
            tail = tail.next;
        }
        int m = sc.nextInt();
        val = sc.nextInt();
        Node second = new Node(val);
        tail = second;
        for(int i=0; i<m-1; i++)
        {
            val = sc.nextInt();
            tail.next = new Node(val);
            tail = tail.next;
        }

        Solution g = new Solution();
        Node res = g.subtract(first, second);
        printList(res);
    }
}

class Solution{
    static Node removeLeadingZeros(Node head) {
        while (head != null && head.data == 0)
            head = head.next;
        return (head == null) ? new Node(0) : head;
    }

    // Helper to reverse linked list
    static Node reverse(Node head) {
        Node prev = null, curr = head, next = null;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    // Compare two lists (return 1 if l1>l2, -1 if l1<l2, 0 if equal)
    static int compare(Node l1, Node l2) {
        int len1 = 0, len2 = 0;
        Node t1 = l1, t2 = l2;
        while (t1 != null) { len1++; t1 = t1.next; }
        while (t2 != null) { len2++; t2 = t2.next; }

        if (len1 > len2) return 1;
        if (len1 < len2) return -1;

        t1 = l1; t2 = l2;
        while (t1 != null) {
            if (t1.data > t2.data) return 1;
            if (t1.data < t2.data) return -1;
            t1 = t1.next;
            t2 = t2.next;
        }
        return 0;
    }

    static Node subtract(Node l1, Node l2)
    {
        // Step 1: Remove leading zeros
        l1 = removeLeadingZeros(l1);
        l2 = removeLeadingZeros(l2);

        // Step 2: Compare both numbers
        int cmp = compare(l1, l2);
        if (cmp == 0)
            return new Node(0); // both equal

        // Step 3: Make sure l1 is the larger number
        if (cmp < 0) {
            Node temp = l1;
            l1 = l2;
            l2 = temp;
        }

        // Step 4: Reverse both lists
        l1 = reverse(l1);
        l2 = reverse(l2);

        // Step 5: Perform subtraction
        Node dummy = new Node(0);
        Node curr = dummy;
        int borrow = 0;

        while (l1 != null) {
            int a = l1.data - borrow;
            int b = (l2 != null) ? l2.data : 0;

            if (a < b) {
                a += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }

            int diff = a - b;
            curr.next = new Node(diff);
            curr = curr.next;

            l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        // Step 6: Reverse result back
        Node result = reverse(dummy.next);

        // Step 7: Remove leading zeros from result
        result = removeLeadingZeros(result);

        return result;
    }

}