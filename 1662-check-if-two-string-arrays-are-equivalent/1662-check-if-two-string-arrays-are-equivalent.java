class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String com1 = String.join("", word1);
        String com2 = String.join("", word2);
        return com1.equals(com2);

    }
}