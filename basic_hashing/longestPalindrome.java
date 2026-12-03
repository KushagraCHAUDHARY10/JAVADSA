409. Longest Palindrome


class Solution {
    public int longestPalindrome(String s) {
        int size = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i=0; i<size; i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int eve=0;
        int odd=0;
        for(int x : map.values()){
            if(x%2==0)
                eve+=x;
            else{
                eve+=(x-1);
                odd = 1;
            }
        }
        return eve+odd;
    }
}
