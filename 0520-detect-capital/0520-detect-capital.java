class Solution {
    public boolean detectCapitalUse(String word) {

        // int count = 0;
        // int small = 0;
        // int first = 0;
        // for (int i = 0; i <= word.length() - 1; i++) {
        //     char c = word.charAt(i);
        //     if (c >= 65 && c <= 90) {
        //         count++;
        //         if (word.charAt(0) >= 65 && word.charAt(0) <= 90) {
        //             first++;
        //         }
        //     } else if (c >= 97 && c <= 122) {
        //         small++;
        //     }
        // }
        // return count == word.length() || small == word.length() || first + small == word.length();
        int upper=0;
        int lower=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch>=65 && ch<=90){
                upper++;
            }
            if(ch>=97 && ch<=122){
                lower++;
            }
        }
        if(upper==word.length()){
            return true;
        }
        if(lower==word.length()){
            return true;
        }
        int start=word.charAt(0);
        if(start>=65 && start<=90 && lower==word.length()-1){
            return true;
        }
        return false;

    }
}