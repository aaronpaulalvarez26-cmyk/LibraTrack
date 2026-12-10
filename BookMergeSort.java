/** Stable Merge Sort for the LibraTrack book catalog, ordered by title. */
public final class BookMergeSort {
    private BookMergeSort() { }

    /**
     * Sorts the supplied dynamic array in place by book title (case-insensitive).
     * Equal titles retain their original relative order (stable sort).
     * Time: O(n log n); auxiliary space: O(n).
     */
    public static void sortByTitle(DynamicArray<Book> books) {
        if (books == null || books.size() < 2) return;
        Book[] values = new Book[books.size()];
        for (int i = 0; i < books.size(); i++) values[i] = books.get(i);
        Book[] temp = new Book[values.length];
        mergeSort(values, temp, 0, values.length - 1);
        for (int i = 0; i < values.length; i++) books.set(i, values[i]);
    }

    private static void mergeSort(Book[] values, Book[] temp, int left, int right) {
        if (left >= right) return;
        int middle = left + (right - left) / 2;
        mergeSort(values, temp, left, middle);
        mergeSort(values, temp, middle + 1, right);
        merge(values, temp, left, middle, right);
    }

    private static void merge(Book[] values, Book[] temp, int left, int middle, int right) {
        int i = left, j = middle + 1, k = left;
        while (i <= middle && j <= right) {
            // <= preserves stability when titles compare equally.
            if (values[i].getTitle().compareToIgnoreCase(values[j].getTitle()) <= 0) {
                temp[k++] = values[i++];
            } else {
                temp[k++] = values[j++];
            }
        }
        while (i <= middle) temp[k++] = values[i++];
        while (j <= right) temp[k++] = values[j++];
        for (int p = left; p <= right; p++) values[p] = temp[p];
    }
}
