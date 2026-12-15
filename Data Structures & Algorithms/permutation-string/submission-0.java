class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left = 0;
        Map<Character,Integer> s1Freq = new HashMap<>();
        Map<Character,Integer> s2Freq = new HashMap<>();

        for(int i = 0; i < s1.length();i++){
            if(!s1Freq.containsKey(s1.charAt(i))){
                s1Freq.put(s1.charAt(i),0);
            }
            s1Freq.put(s1.charAt(i),s1Freq.get(s1.charAt(i)) + 1);
        }

        for(int right = left + s1.length() - 1; right < s2.length(); right++){
            
            if(s2Freq.isEmpty()){

                for(int i = left; i <= right; i++){
                    if(!s2Freq.containsKey(s2.charAt(i))){
                        s2Freq.put(s2.charAt(i),0);
                    }
                    s2Freq.put(s2.charAt(i),s2Freq.get(s2.charAt(i)) + 1);
                }

            }else {
                char removed = s2.charAt(left - 1);
                char added = s2.charAt(right);

                s2Freq.put(removed, s2Freq.get(removed) - 1);

                if (s2Freq.get(removed) == 0) {
                    s2Freq.remove(removed);
                }

                s2Freq.put(added, s2Freq.getOrDefault(added, 0) + 1);
            }

            if(s1Freq.equals(s2Freq)){
                return true;
            }

            left++;
           
        }

        return false;
    }
}