class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map <Character,Integer> lastseen= new HashMap<>();
        int maxLength=0;
        int left=0;
        for(int right=0;right<s.length();right++){
            char currentChar=s.charAt(right);
            if(lastseen.containsKey(currentChar) && lastseen.get(currentChar)>=left){
                left=lastseen.get(currentChar)+1;

            }
            lastseen.put(currentChar,right);
            maxLength=Math.max(maxLength,right-left+1);
        }
        return maxLength;
        
    }
}