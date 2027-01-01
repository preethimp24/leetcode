
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        // Step 1: Create a PriorityQueue
        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) ->
                Integer.compare(a.val, b.val));

        // Step 2: Add the first node of each list
        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }

        // Step 3: Create a dummy node
        ListNode dummy = new ListNode(0);

        // Step 4: Create a current pointer
        ListNode current = dummy;

        // Step 5: Process the PriorityQueue
        while (!pq.isEmpty()) {

            // Get the smallest node
            ListNode small = pq.poll();

            // Attach it to the result
            current.next = small;
            current = current.next;

            // Add the next node of the same list
            if (small.next != null) {
                pq.add(small.next);
            }
        }

        // Step 6: Return the merged linked list
        return dummy.next;
    }
}
