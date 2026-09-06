class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        int i=0,j=n-1;
        String ns=s.toLowerCase();
        System.out.println(ns);
        while(i<j) {
            char iChar=ns.charAt(i);
            char jChar=ns.charAt(j);
            if(!Character.isDigit(iChar) && !(iChar>='a' && iChar<='z')) {
                i++;
                continue;
            }
            if(!Character.isDigit(jChar) && !(jChar>='a' && jChar<='z')) {
                j--;
                continue;
            }
            // iChar=ns.charAt(i);
            // jChar=ns.charAt(j);

            if(iChar!=jChar) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
