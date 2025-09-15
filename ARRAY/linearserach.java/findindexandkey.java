// package ARRAY.linearserach.java;
//que- find the element x in the array .take array and x as input

import java.util.Scanner;

public class findindexandkey {
  public static void main(String args[]){
 Scanner sc=new Scanner(System.in);
 System.out.print("enter target element:");
 int x=sc.nextInt();
 System.out.print("enter array size");
 int n=sc.nextInt();
 int[]arr=new int[n];
 System.out.print("enter array element:");
 for(int i=0;i<n;i++){
  arr[i]=sc.nextInt();
  }
  boolean flag=false;//false menas not found
  for(int i=0;i<n;i++){
    if(arr[i]==x){
      flag =true; //true menas found
      break;
    

    }
    }
    if(flag==true)
      System.out.println("element found");
      else 
        System.out.println("not found:");
      
    }
  }
  


