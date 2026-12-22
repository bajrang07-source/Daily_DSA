class Solution {
    public boolean isAnagram(String s, String t) {
        int s1 = s.length();
        int s2 = t.length();

        if(s1 != s2) return false;

//------------     APPROACH 1      ---------------------

        // StringBuilder sb = new StringBuilder(t);
        // for(int i = 0; i < s1; i++) {
        //     boolean flag = false;
        //     for(int j = 0; j < s2; j++) {
        //         if(s.charAt(i) == sb.charAt(j)) {
        //             sb.replace(j, j+1, " ");
        //             flag = true;
        //             break;
        //         }
        //     }
        //     if(!flag) return false;
        // }
        // return true;

//------------     APPROACH 2      ---------------------

        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s1; i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        for(int j = 0; j < s2; j++) {
            if(map.containsKey(t.charAt(j))) {
                int val = map.get(t.charAt(j));
                if(val <= 0) return false;
                else {
                    map.replace(t.charAt(j), map.getOrDefault(t.charAt(j), 0) - 1);
                }
            }
            else return false;
        }
        return true;
    }
}