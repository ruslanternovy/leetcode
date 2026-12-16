public class Recursion1 {
    public void reverseString(char[] str) {
        if (str == null || str.length == 0) {
            return;
        }

        helper(0, str.length-1, str);
    }

    public void helper(int start, int end, char[] str) {
        if(start >= end) {
            return;
        }

        //swap between the first and the last elements
        char tmp = str[start];
        str[start] = str[end];
        str[end] = tmp;

        helper(start + 1, end -1, str);
    }
}
