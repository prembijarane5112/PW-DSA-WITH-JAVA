// package ARRAY.linearserach.java;
//find the second largest elememt of the given array
public class secondlargest {
  public static void main(String[] args) {
    int []arr={-10,-8,-12,4,-6,-23,-8,-24};
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      max=Math.max(max,arr[i]);
    }
    int smx=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      if(arr[i] != max){
      smx=Math.max(smx,arr[i]);
    }
  }
  System.out.println("first max value is:"+max);
  System.out.println( "second max value is:"+smx);
}
}
