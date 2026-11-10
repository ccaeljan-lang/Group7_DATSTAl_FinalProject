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

}