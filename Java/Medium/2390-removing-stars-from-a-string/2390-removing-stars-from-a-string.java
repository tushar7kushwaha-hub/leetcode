import java.util.*;
class Solution {
    public String removeStars(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(int i=0;i<s.length();i++){
            char str = s.charAt(i);
            if(str != '*'){
                stack.add(str);
            }else{
                stack.removeLast();
            }
        }
        StringBuilder result = new StringBuilder();
        for(char c : stack){
            result.append(c);
        }
        return result.toString();
    }
}