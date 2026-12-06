//************************************************************
//                     Pinsoe Gustave
//                       Program #8
//                     Due 12/08/2026
//  This is the main driver file that contains an unsorted array
//          and gets sorted using Merge sort algorithm.
//************************************************************

public class MSDriver {
    public static void main(String[] args) {

        MergeSort ms = new MergeSort();
        int[] numbers = {5,3,11,9,2,6,4,1,7,12,10};

        if (numbers.length == 0) {
            System.out.println("The array is empty. Use ");
        } else {
            ms.mergeSort(numbers);
            System.out.println("The sorted array: ");
            ms.print(numbers);
        }
    }
}
