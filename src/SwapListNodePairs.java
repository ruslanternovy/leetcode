class ListNodeSwap {
    int val;
    ListNodeSwap next;
    ListNodeSwap() {}
    ListNodeSwap(int val) {this.val = val;}
    ListNodeSwap(int val, ListNodeSwap next) { this.val = val; this.next = next; }

}
public class SwapListNodePairs {
    public ListNodeSwap swapPairs(ListNodeSwap head) {
        if(head == null || head.next == null) {
            return head;
        }

        ListNodeSwap first = head;
        ListNodeSwap second = head.next;
        first.next = swapPairs(second.next);
        second.next = first;

        return second;
    }
}
