public class Quicksort {
    //print function
    public static void PrintArr(int arr[]){
        for (int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    //sort --fn

    public static void qsort(int arr[], int si, int ei){
        if(si >= ei){
            return;
        }
        //last element
        int pIndx= partition(arr, si, ei);
        //left part
        qsort(arr, si, pIndx-1);
        //right part
        qsort(arr, pIndx+1, ei);

    }
    
    //partition --fn
    public static int partition(int arr[],int si,int ei){
        int pivot = arr[ei];
        int i = si-1;
        for(int j=si;j<ei;j++){
            if(arr[j] <= pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        //fix pivot
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;

    }
    public static void main (String args[]){
        int arr[] = {6,3,9,2,5};
        qsort(arr, 0, arr.length-1);
        PrintArr(arr);
    }
    
}
