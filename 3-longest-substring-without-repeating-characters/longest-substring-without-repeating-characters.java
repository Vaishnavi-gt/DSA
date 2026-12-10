class Solution {
    public static int lengthOfLongestSubstring(String s) {

    String res = "";

    for (int i = 0; i < s.length(); i++) {

        String temp = "";

        for (int j = i; j < s.length(); j++) {

            char ch = s.charAt(j);

            if (temp.contains(String.valueOf(ch))) {
                break;
            }

            temp += ch;
        }

        if (temp.length() > res.length()) {
            res = temp;
        }
    }

    return res.length();
}
        

        
    
}