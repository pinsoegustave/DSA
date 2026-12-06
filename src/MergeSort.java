//************************************************************
//                     Pinsoe Gustave
//                       Program #8
//                     Due 12/08/2026
//  This file contains merge sort methods that creates subarrays
//     from a given array, sorts the numbers and merges the
//      subarrays back together with a full sorted array.
//************************************************************

public class MergeSort {

    public void merge(int[] array, int left, int mid, int right, int[] temp) {
        int a = left;
        int b = mid + 1;
        int c = left;

        while (a <= mid && b <= right) {
            if (array[a] <= array[b]) {
                temp[c] = array[a];
                a++;
            }  else {
                temp[c] = array[b];
                b++;
            }
            c++;
        }
        while (a <= mid) {
            temp[c] = array[a];
            c++;
            a++;
        }
        while (b <= right) {
            temp[c] = array[b];
            b++;
            c++;
        }
        for (int i = left; i <= right; i++) {
            array[i] = temp[i];
        }
    }

    public void mergeSort(int[] array) {
        int n = array.length;
        int[] tempo = new int[n];

        for (int x = 1; x < n; x = x*2) {
            for (int left = 0; left < n-x; left = left + x*2) {
                int middle = left + x - 1;
                int right = left + 2 * x - 1;

                if (right >= n) {
                    right = n - 1;
                }
                merge(array, left, middle, right, tempo);
            }
        }
    }
    public void print(int[] array) {
        for (int y = 0; y < array.length; y++) {
            System.out.print(array[y] + " ");
        }
        System.out.print(" ");
    }

}
