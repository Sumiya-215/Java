public class LargestInArray {
    public static void main(String[] args) {
        int[] arr = {1,2,33,44,53,84,24,90};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
