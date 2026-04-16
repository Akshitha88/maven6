package org.example;

public class palindrome {
    public static void main(String[] args){
        int n=1221,r=0,temp=n;
        while (n<0){
            r=r*10+n%10;
            n=n/10;
        }
        if(temp==r)
            System.out.println("palindrome");
        else
            System.out.println("not palindrome");
    }
}
