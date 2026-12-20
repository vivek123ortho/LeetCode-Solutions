import java.util.*;
class Solution {
    public int mySqrt(int x){
    if(x==1 || x==0){
        return x;
    }
    int i=1;
    while(i<=x){
        if((long)i*i>x){
            return i-1;
        }
        i++;
        
    }
     return i-1;
    }
}