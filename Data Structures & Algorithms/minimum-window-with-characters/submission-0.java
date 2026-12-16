class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()){
            return "";
        }
        
        Map<Character,Integer> tFreq = new HashMap<>();
        Map<Character,Integer> sFreq = new HashMap<>();

        for(int i = 0; i < t.length();i++){
            tFreq.put(t.charAt(i),tFreq.getOrDefault(t.charAt(i), 0) + 1);
        }

        int left = 0;
        int required = tFreq.size();
        int formed = 0;

        int minStart = 0;
        int minLength = Integer.MAX_VALUE;

        for(int right = 0; right < s.length(); right++){

            char rightChar = s.charAt(right);

            sFreq.put(rightChar, sFreq.getOrDefault(rightChar, 0) + 1);

            if(tFreq.containsKey(rightChar) &&
            sFreq.get(rightChar).equals(tFreq.get(rightChar))){
                formed++;
            }

            while(formed == required){

                int windowLength = right - left + 1;

                if(windowLength < minLength){
                    minLength = windowLength;
                    minStart = left;
                }

                char leftChar = s.charAt(left);

                if(tFreq.containsKey(leftChar) &&
                sFreq.get(leftChar).equals(tFreq.get(leftChar))){
                    formed--;
                }

                sFreq.put(leftChar, sFreq.get(leftChar) - 1);
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE
            ? ""
            : s.substring(minStart, minStart + minLength);

    }
}