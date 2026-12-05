public class MSDriver {
    public static void main(String[] args) {

        MergeSort ms = new MergeSort();
        int[] numbers = {7,3,2,6,1,9,3,2,7,4,5};

        ms.mergeSort(numbers);
        System.out.println("The sorted array: ");
        ms.print(numbers);
    }
}
