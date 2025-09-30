//find the largest and smallest number in an array
package beginner;

public class LandSarray {
    public static void main(String[] args){
        int[] arr = {3,5,7,2,8,1};
        int largest = arr[0];
        int smallest=arr[0];
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
            if(arr[i]<smallest){
                smallest = arr[i];
            }
        }
        System.out.println("largest number is "+largest);
        System.out.println("smalest number is "+smallest);
    }
}
