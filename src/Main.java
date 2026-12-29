import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.add(new Book("111", "The Hobbit", "J.R.R. Tolkien"));
        library.add(new Book("222", "Dune", "Frank Herbert"));
        library.add(new Book("333", "Emma", "Jane Austen"));

        Scanner in = new Scanner(System.in);
        System.out.println("Commands: list, search <text>, checkout <isbn>, return <isbn>, quit");

        while (true) {
            System.out.print("> ");
            if (!in.hasNextLine()) break;
            String[] parts = in.nextLine().trim().split(" ", 2);
            String arg = parts.length > 1 ? parts[1] : "";

            switch (parts[0]) {
                case "list" -> library.all().forEach(System.out::println);
                case "search" -> library.search(arg).forEach(System.out::println);
                case "checkout" -> library.checkout(arg);
                case "return" -> library.giveBack(arg);
                case "quit" -> { return; }
                default -> System.out.println("Unknown command");
            }
        }
    }
}
