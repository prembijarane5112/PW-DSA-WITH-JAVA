package ARRAY;

// public class quearray {
//   public static void main(String[] args) {
      
  
//   int[] marks = {64,75,87,34,78,17};
//   for(int i=0;i<marks.length;i++){
//     if(marks[i]<35){ 
//       System.out.print(i + " ");
//     }
//   }
// }  
// }



// calcualte sum of all the element in the given array
// public class quearray{
//   public static void main(String[] args) {
//       int[] arr={81,17,54,35,25,75};
//       int sum=0;
//       for(int i=0;i<arr.length;i++){
//         sum+=arr[i];
//         sum++;

//       }
//       System.out.print("sum of the given array is:"+sum);
//   }



//print product of they array
public class quearray{
  public static void main(String[] args) {
    

  int[] arr={3,5,1,2,4,7};
  int mul=1;
  for(int i=1;i<arr.length;i++){
    mul*=arr[i];
    mul++;
  }
  System.out.print("multiplication if array is:"+mul);
}
}
