class Solution {
    public boolean rotateString(String s, String goal) {
        int s1 = s.length();
        int s2 = goal.length();

        if(s1 != s2) return false;

//--------------- APPROACH 1 ------------------------------

        Character ch = s.charAt(0);
        int pos = -1;
        for(int i = 0; i < s2; i++) {
            boolean flag = true;
            if(goal.charAt(i) == ch) {
                pos = i;
                
                for(int j = 0; j < s1; j++) {
                    if(s.charAt(j) != goal.charAt(pos%s2)) {
                        flag = false;
                        break;
                    }
                    pos++;
                }
                if(flag) return true;
            }
        }
        return false;

//--------------- APPROACH 2 ------------------------------

        // if(s.equals(goal)) return true;
        // char[] charArray = s.toCharArray();

        // for(int i = 0; i < s1; i++) {
        //     int left = 0;
        //     int right = s1 - 1;

        //     while(left != right) {
        //         char ch = charArray[right];
        //         charArray[right] = charArray[left];
        //         charArray[left] = ch;

        //         left++;
        //         right--;
        //     }
        //     String str = new String(charArray);
        //     if(str.equals(goal)) return true;
        //     else charArray = str.toCharArray();
        // }
        // return false;

//--------------------      APPROACH 3      --------------------

        // String str = s + s;
        // return str.contains(goal);
    }
}