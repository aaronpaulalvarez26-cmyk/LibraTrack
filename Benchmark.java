/** Timing harness for Appendix C. Run: java Benchmark */
public class Benchmark {
    static Object sink;
    static final int WARMUP = 5, TRIALS = 10;

    interface Job { void run(); }

    static void time(String name, int n, int ops, Job job) {
        for (int i = 0; i < WARMUP; i++) job.run();
        double sum = 0, min = 1e18, max = 0;
        for (int i = 0; i < TRIALS; i++) {
            long t = System.nanoTime();
            job.run();
            double per = (System.nanoTime() - t) / (double) ops;
            sum += per; min = Math.min(min, per); max = Math.max(max, per);
        }
        System.out.printf("%s\t%d\t%.1f\t%.1f\t%.1f%n", name, n, sum / TRIALS, min, max);
    }

    static Book find(DynamicArray<Book> books, String id) {   // same loop as LibrarySystem.findBook
        for (int i = 0; i < books.size(); i++)
                if (books.get(i).getId().equalsIgnoreCase(id)) return books.get(i);
        return null;
    }

    public static void main(String[] args) {
        for (int n : new int[] {100, 1_000, 10_000, 100_000}) {
            DynamicArray<Book> books = new DynamicArray<>();
            for (int i = 1; i <= n; i++) books.add(new Book(String.format("B%06d", i), "T", "A", "C"));
            String[][] cases = {{"Search: first", "B000001"}, {"Search: middle", String.format("B%06d", n / 2)},
                {"Search: last", String.format("B%06d", n)}, {"Search: missing", "X999999"}};
            for (String[] c : cases)
                    time(c[0], n, 200, () -> { for (int k = 0; k < 200; k++) sink = find(books, c[1]); });
            time("Build + Merge Sort by title (per item)", n, n, () -> {
                DynamicArray<Book> unsorted = new DynamicArray<>();
                for (int i = n; i >= 1; i--)
                    unsorted.add(new Book(String.format("B%06d", i), String.format("Title %06d", i), "A", "C"));
                BookMergeSort.sortByTitle(unsorted);
                sink = unsorted;
            });
            time("DynamicArray add (per item)", n, n, () -> {
                DynamicArray<Integer> a = new DynamicArray<>();
                for (int i = 0; i < n; i++) a.add(i);
                sink = a; });
            time("Queue enqueue+dequeue (per pair)", n, n, () -> {
                SimpleQueue<Integer> q = new SimpleQueue<>();
                for (int i = 0; i < n; i++) q.enqueue(i);
                while (!q.isEmpty()) sink = q.dequeue(); });
            SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
            // build without timing; add() walks to the tail each time
            for (int i = 0; i < Math.min(n, 100_000); i++) list.add(i);
            time("LinkedList one append at size n", n, 20, () -> {
                for (int k = 0; k < 20; k++) { list.add(-1); list.remove(-1); } });
            time("LinkedList full traversal", n, 20, () -> {
                for (int k = 0; k < 20; k++) sink = list.find(x -> x == -5); });
        }
    }
}
