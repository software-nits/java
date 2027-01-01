package com.java.practice.allString;

public class PermuteString {
    //Function for swapping the characters at position I with character at position j
    public static String swapString(String a, int i, int j) {
        char[] b =a.toCharArray();
        char ch = b[i];
        b[i] = b[j];
        b[j] = ch;
        return String.valueOf(b);
    }

    static void main() {
        String str = "ABCD";
        int len = str.length();
        System.out.println("All the permutations of the string are: ");
        generatePermutation(str, 0);
        System.out.println("All the permutations of the string are: ");
        permutation(str.toCharArray(), 0, str,0);
    }

    //Function for generating different permutations of the string
    public static void generatePermutation(String str, int start) {
        //Prints the permutations
        if (start == str.length()-1) System.out.println(str);
        else {
            for (int i = start; i < str.length(); i++) {
                //Swapping the string by fixing a character
                str = swapString(str,start,i);
                //Recursively calling function generatePermutation() for rest of the characters
                generatePermutation(str,start+1);
                //Backtracking and swapping the characters again.
                str = swapString(str,start,i);
            }
        }
    }

    private static void permutation(char[] perm, int pos, String str, int count) {
        if (pos == perm.length) {
            System.out.println(new String(perm));
            System.out.println(count);
        } else {
            for (int i = 0 ; i < str.length() ; i++) {
                perm[pos] = str.charAt(i);
                permutation(perm, pos+1, str, count++);
            }
        }
    }
}
