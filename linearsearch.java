public class linearsearch{
    public static void main(String[] args) {
       int[] nums={1,22,32,4,14};
       int target=14;
       int n=search(nums,target);
       System.out.println(n);
    }
    static int search(int[] arr,int target){
       if(arr.length==0){
        return -1;
       }
       for(int i=0;i<arr.length;i++){
        int element=arr[i];
        if(element==target){
            return i;
        }
       }
   return -1;
    }
}