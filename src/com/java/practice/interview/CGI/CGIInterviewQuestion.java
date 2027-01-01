package com.java.practice.interview.CGI;

public class CGIInterviewQuestion {
    static void main() {
        int a = 127;
        int b = 127;
        int c = 128;
        int d = 128;
        System.out.println(a==b);
        System.out.println(c==d);
        String str = null;
        System.out.println(str);

        CGIInterviewQuestion q = new CGIInterviewQuestion();
        q.print(null);
        System.out.println(binarySearch());
    }
    public static int binarySearch(){
        int target = 7;
        int [] array = {1, 3, 5, 7, 9, 11};
        int left=0;
        int right = array.length;
        while(left<=right){
            int mid = (left+right)/2;
            if(array[mid]==target) return mid;
            else if(target>array[mid]){
                left=mid+1;
            }else right= mid-1;
        }
        return -1;
    }

    public void print(Object obj){
        System.out.println("obj");
    }

    public void print(String str){
        System.out.println("str");
    }


}
