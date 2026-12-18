class Solution {
    public int compress(char[] chars) {
        int indx =0;
        for(int i=0;i<chars.length;i++){
            int j=i;
            int count =0;
            while(j<chars.length && chars[i]==chars[j]){
                count++;
                j++;
            }
            chars[indx++] = chars[i];
            if(count>1){
                String s = String.valueOf(count);
                for(char c : s.toCharArray()){
                    chars[indx++] = c;
                }
            }
            i=j-1;
        }
        return indx;
    }
}