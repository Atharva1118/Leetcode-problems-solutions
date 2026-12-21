class Solution {
    public String reverseWords(String s) {
        String[] list = s.trim().split("\\s+");
        int i = 0;
        int j = list.length - 1;

        while (i < j) {
            String temp = list[i];
            list[i] = list[j];
            list[j] = temp;
            i++;
            j--;
        }

        return String.join(" ", list);
    }
}
