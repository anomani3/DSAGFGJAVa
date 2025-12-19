package org.ashraf.mathematics;

public class Palendrome {
    public boolean isPal(int x) {
        int rev = 0;
        int temp=x;
        while(temp != 0){
            int ld=temp%10;
            rev=rev*10+ld;
            temp=temp/10;
        }
        return (rev==x);


    }
    public void isPal2(int y){
        int rev=0;
        int temp=y;
        while(temp!= 0){
            int ld=temp%10;
            rev=rev*10+ld;
            temp=temp/10;
        }
        if (rev==y){
            System.out.println("Nuber   "+y+"  Is a palendrome Number");
        }
        else {
            System.out.println("number  "+y+"  Not a palendrme number");
        }
    }


}

