public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int target=10;
        int value=search(arr,target);
        System.out.print(value);
    }
    public static int search(int[] arr,int k){
        int low = 0,high = arr.length;
        int idx=-1;
        while(low <= high){
            int mid = (low+high)/2;
            if(arr[mid] == k){
                idx=k;
                break;
                
            }
            else if(arr[mid]<k){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return idx;
    }
}
