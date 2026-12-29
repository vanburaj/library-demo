public class LibraryTest {
    static int failures = 0;

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS " : "FAIL ") + name);
        if (!ok) failures++;
    }

    public static void main(String[] args) {
        Library lib = new Library();
        lib.add(new Book("111", "The Hobbit", "J.R.R. Tolkien"));

        check("find by isbn", lib.findByIsbn(new String("111")) != null);
        check("search ignores case", lib.search("hobbit").size() == 1);

        boolean clear = false;
        try {
            lib.checkout("999");
        } catch (IllegalArgumentException e) {
            clear = true;
        } catch (RuntimeException e) {
            // wrong exception type
        }
        check("unknown isbn throws IllegalArgumentException", clear);

        System.exit(failures == 0 ? 0 : 1);
    }
}
