public class RemoveNthNode {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        // Ponteiros começam na cabeça da lista
        ListNode right = head;
        ListNode left = head;

        // Avança o ponteiro da direita n passos
        for (int i = 0; i < n; i++) {
            right = right.next;
        }

        // Caso especial: remover o primeiro nó
        if (right == null) {
            return head.next;
        }

        // Avança os dois ponteiros até o fim
        while (right.next != null) {
            left = left.next;
            right = right.next;
        }

        // Remove o nó alvo
        left.next = left.next.next;

        return head;
    }

}

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}