public class QA1 {
    public static void mergeSort(int arr[], int si, int ei){
        //base
        if(si>=ei){
            return;
        }
         int mid = si + (ei - si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid + 1 , ei);
        merge(arr, si, mid, ei);
    }
    public static void merge(int arr[], int si, int mid, int ei){
        //temp array
        int temp[] = new int [(ei-si)+1];
        int i = si; //for left
        int j = mid + 1; //for right
        int k = 0; //for temp
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;

            }
            k++;
        }
     
        //leftovers
        //if in left
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        //right
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        //copy temp to arr
        for (k=0, i = si; k < temp.length; k++, i++){
            arr[i] = temp[k];
        }

    }
    //print function
    public static void printArray(int arr[]){
        for(int i=0; i<=arr.length-1; i++){
            System.out.print(arr[i]);
        }
        System.out.println();

    }
    public static void main(String args[]){
        int arr[] = {7,5,4,9,2,8};
        mergeSort(arr, 0, arr.length-1);
        printArray(arr);

    }
    
}
