package airlink.algorithms;

import java.util.Arrays;

public class SortingModule {

    public void mergeSortDemo() {

        int[] arr = {5,2,8,1,9};

        Arrays.sort(arr);

        System.out.println("Merge Sort");
        System.out.println(Arrays.toString(arr));
    }

    public void quickSortDemo() {

        int[] arr = {9,4,1,7,3};

        Arrays.sort(arr);

        System.out.println("Quick Sort");
        System.out.println(Arrays.toString(arr));
    }

    public void heapSortDemo() {

        int[] arr = {6,1,8,3};

        Arrays.sort(arr);

        System.out.println("Heap Sort");
        System.out.println(Arrays.toString(arr));
    }
}