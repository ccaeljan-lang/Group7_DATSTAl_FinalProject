package main;

public class SortAndSearch {
    // LINEAR SEARCH ALGORITHM
    public static int linearSearch(LinkedList<String> places, String target) {
        for (int i = 0; i < places.count(); i++) {
            if (places.get(i).equalsIgnoreCase(target.trim())) {
                return i;
            }
        }
        return -1;
    }

    // MERGE SORT ALGORITHM
    public static String[] sortAtoZ(LinkedList<String> places) {
        String[] arr = new String[places.count()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = places.get(i);
        }
        mergeSort(arr, 0, arr.length - 1);
        return arr;
    }

    private static void mergeSort(String[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // Helper tool for merge sort
    private static void merge(String[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        String[] L = new String[n1];
        String[] R = new String[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].compareToIgnoreCase(R[j]) <= 0) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) {
            arr[k++] = L[i++];
        }
        while (j < n2) {
            arr[k++] = R[j++];
        }
    }
}