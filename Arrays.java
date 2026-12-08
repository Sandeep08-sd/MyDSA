//Problems on Array

import java.util.*;

public class Arrays {
    public static void main(String ar[]){
        Scanner sc = new Scanner(System.in);
        int[] arr = {10,100,1000,10000,100000};
        //int[] arr1={2,0,12,0,22,0,32,0,42,0};
        Reverse rev = new Reverse(arr);
        rev.ReversedArray();
        System.out.print("How Many Numbers:");
        int n = sc.nextInt();
         int[] arr1 = new int[n];
        System.out.println("Enter "+n+" numbers:\n");
        for(int i=0;i<n;i++){
            arr1[i] = sc.nextInt();
        }
        MoveZero mv0 = new MoveZero(arr1);
        mv0.MovedZeros();
    }
    
}
/*Reverse an array */
class Reverse{
    int[] reverse;
    public Reverse(int[] reverse){
        this.reverse=reverse;
    } 
    public void ReversedArray(){
        int counts = reverse.length;
        int k=counts-1;
        for(int i=0;i<counts/2;i++){
            int j = reverse[i];
            reverse[i]=reverse[k];
            reverse[k]=j;
            k--;
        }
        for(int i: reverse){
            System.out.println(i);
        }
    }
}
/*Move all the 0s to last */
class MoveZero{
    int[] arrs;
    public MoveZero(int[] arrs){
         this.arrs = arrs; 
    }
    public void MovedZeros(){
        int l = 0;
        int r = 1;
        while(r<arrs.length){
            if(arrs[l]!=0){
                l++;
                r++;
                //continue;
            }else /*if(arrs[l]==0)*/{
                int temp=arrs[l];
                if(arrs[r]!=0){
                    arrs[l]=arrs[r];
                    arrs[r]=temp;
                    l++;
                    r++;
                 }else{
                    r++;
                }

            }

        }
        for(int a:arrs){
            System.out.print(" "+a);
        }
    }
}




