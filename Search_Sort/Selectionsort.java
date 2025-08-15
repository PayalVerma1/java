package Search_Sort;

public class Selectionsort {
    public static void sort(int arr[]){
        int i ,j,minindex,temp;
        for(i=0;i<arr.length-1;i++){
            minindex=i;
            for(j=i+1;j<arr.length;j++){
                if(arr[j] < arr[minindex]){
                    minindex = j;
                }
            }
            temp = arr[minindex];
            arr[minindex] = arr[i];
            arr[i] = temp;
        }

    }
    public static void main(String[] args) {
        int arr[] = {5, 8, 3, 2, 1};
        sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
