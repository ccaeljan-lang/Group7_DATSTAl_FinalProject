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

    // INSERTION SORT ALGORITHM (A-Z, ignores upper/lower case)
    public static String[] sortAtoZ(LinkedList<String> items) {
        String[] arr = new String[items.count()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = items.get(i);
        }

        for (int i = 1; i < arr.length; i++) {
            String key = arr[i];
            int j = i - 1;

            // Shift larger items one step to the right
            while (j >= 0 && arr[j].compareToIgnoreCase(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }
}