1189. Maximum Number of Balloons
Given a string text, you want to use the characters of text to form as many instances of the word "balloon" as possible.
You can use each character in text at most once. Return the maximum number of instances that can be formed.

class Solution {
    public int maxNumberOfBalloons(String text) {
        int x = text.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<x; i++){
            char ch = text.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        int b = map.getOrDefault('b', 0);
        int a = map.getOrDefault('a', 0);
        int l = map.getOrDefault('l', 0)/2;
        int o = map.getOrDefault('o', 0)/2;
        int n = map.getOrDefault('n', 0);

        return Math.min(Math.min(Math.min(b,a), Math.min(l,o)), n);
    }
}