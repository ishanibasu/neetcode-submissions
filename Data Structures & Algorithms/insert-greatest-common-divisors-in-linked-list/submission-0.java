class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        // If there are fewer than 2 nodes, no insertions are needed
        if (head == null || head.next == null) {
            return head;
        }

        ListNode curr = head;

        while (curr != null && curr.next != null) {
            int gcdVal = gcd(curr.val, curr.next.val);
            
            // Create the new node and link it between curr and curr.next
            ListNode gcdNode = new ListNode(gcdVal, curr.next);
            curr.next = gcdNode;
            
            // Move pointer past the newly inserted node to the original next node
            curr = gcdNode.next;
        }

        return head;
    }

    // Helper method to find GCD using the Euclidean algorithm
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
