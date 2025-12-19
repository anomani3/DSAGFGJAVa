package org.ashraf.mathematics;

public class CountDigit {
    public int countDigit(int x){
        int res=0;
        while(x>0){
            x=x/10;
            res++;
        }
        return res;
    }

}
