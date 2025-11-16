package Coursework;

import java.util.Scanner;

/**
 * Online Bookstore Order Processing System
 * Demonstrates: Queue (FIFO), Stack (LIFO), Sorting, and Searching
 */

class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int compareTo(Book other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public String toString() {
        return title + " by " + author + " - $" + String.format("%.2f", price);
    }
}

class Order {
    private int orderId;
    private String customerName;
    private Book[] books;
    private int bookCount;

    public Order(int orderId, String customerName, int maxBooks) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.books = new Book[maxBooks];
        this.bookCount = 0;
    }

    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        }
    }

    public Book[] getBooks() {
        Book[] result = new Book[bookCount];
        for (int i = 0; i < bookCount; i++) {
            result[i] = books[i];
        }
        return result;
    }

    public void setBooks(Book[] sortedBooks) {
        this.books = sortedBooks;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getTotalPrice() {
        double total = 0;
        for (int i = 0; i < bookCount; i++) {
            total += books[i].getPrice();
        }
        return total;
    }
}

class OrderQueue {
    private Order[] orders;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public OrderQueue(int capacity) {
        this.capacity = capacity;
        this.orders = new Order[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean enqueue(Order order) {
        if (size == capacity) return false;
        rear = (rear + 1) % capacity;
        orders[rear] = order;
        size++;
        return true;
    }

    public Order dequeue() {
        if (isEmpty()) return null;
        Order order = orders[front];
        front = (front + 1) % capacity;
        size--;
        return order;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

class BookStack {
    private String[] stack;
    private int top;
    private int capacity;

    public BookStack(int capacity) {
        this.capacity = capacity;
        this.stack = new String[capacity];
        this.top = -1;
    }

    public boolean push(String item) {
        if (top == capacity - 1) return false;
        top++;
        stack[top] = item;
        return true;
    }

    public String pop() {
        if (isEmpty()) return null;
        String item = stack[top];
        top--;
        return item;
    }

    public String peek() {
        if (isEmpty()) return null;
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}

class Algorithms {
    public static void insertionSort(Book[] books) {
        for (int i = 1; i < books.length; i++) {
            Book key = books[i];
            int j = i - 1;
            while (j >= 0 && books[j].compareTo(key) > 0) {
                books[j + 1] = books[j];
                j--;
            }
            books[j + 1] = key;
        }
    }

    public static int binarySearch(Order[] orders, int targetId) {
        int left = 0;
        int right = orders.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int midId = orders[mid].getOrderId();
            if (midId == targetId) {
                return mid;
            } else if (midId < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void sortOrders(Order[] orders) {
        for (int i = 1; i < orders.length; i++) {
            Order key = orders[i];
            int j = i - 1;
            while (j >= 0 && orders[j].getOrderId() > key.getOrderId()) {
                orders[j + 1] = orders[j];
                j--;
            }
            orders[j + 1] = key;
        }
    }

    // Sort books by author
    public static void sortByAuthor(Book[] books) {
        for (int i = 1; i < books.length; i++) {
            Book key = books[i];
            int j = i - 1;
            while (j >= 0 && books[j].getAuthor().compareToIgnoreCase(key.getAuthor()) > 0) {
                books[j + 1] = books[j];
                j--;
            }
            books[j + 1] = key;
        }
    }

    // Sort books by price
    public static void sortByPrice(Book[] books) {
        for (int i = 1; i < books.length; i++) {
            Book key = books[i];
            int j = i - 1;
            while (j >= 0 && books[j].getPrice() > key.getPrice()) {
                books[j + 1] = books[j];
                j--;
            }
            books[j + 1] = key;
        }
    }

    // Search for book by title (linear search)
    public static int searchBookTitle(Book[] books, String searchTitle) {
        for (int i = 0; i < books.length; i++) {
            if (books[i].getTitle().toLowerCase().contains(searchTitle.toLowerCase())) {
                return i;
            }
        }
        return -1;
    }
}

public class OnlineBookstoreSystem {
    private static OrderQueue queue = new OrderQueue(10);
    private static Book[] availableBooks = {
        new Book("The Great Gatsby", "F. Scott Fitzgerald", 12.99),
        new Book("To Kill a Mockingbird", "Harper Lee", 14.99),
        new Book("1984", "George Orwell", 13.99),
        new Book("Pride and Prejudice", "Jane Austen", 11.99),
        new Book("The Catcher in the Rye", "J.D. Salinger", 13.50)
    };
    private static Order[] processedOrders = new Order[10];
    private static int orderCount = 0;
    private static int nextOrderId = 101;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Online Bookstore System ===\n");

        while (true) {
            showMenu();
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: browseBook(scanner); break;
                case 2: placeOrder(scanner); break;
                case 3: processOrder(); break;
                case 4: searchOrder(scanner); break;
                case 5:
                    System.out.println("\nThank you!");
                    scanner.close();
                    return;
                default: System.out.println("Invalid option.\n");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Browse books");
        System.out.println("2. Place order");
        System.out.println("3. Process order");
        System.out.println("4. Search order");
        System.out.println("5. Exit");
    }

    private static void browseBook(Scanner scanner) {
        System.out.println("\nAvailable Books:");
        displayBooks(availableBooks);
        
        System.out.println("\n--- Browse Options ---");
        System.out.println("1. Sort by author");
        System.out.println("2. Sort by price");
        System.out.println("3. Search book title");
        System.out.print("Choose option (or 0 to go back): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 0) {
            return;
        }
        
        Book[] booksToDisplay = new Book[availableBooks.length];
        for (int i = 0; i < availableBooks.length; i++) {
            booksToDisplay[i] = availableBooks[i];
        }
        
        switch (choice) {
            case 1:
                Algorithms.sortByAuthor(booksToDisplay);
                System.out.println("\nBooks sorted by author:");
                displayBooks(booksToDisplay);
                break;
            case 2:
                Algorithms.sortByPrice(booksToDisplay);
                System.out.println("\nBooks sorted by price:");
                displayBooks(booksToDisplay);
                break;
            case 3:
                System.out.print("\nEnter book title to search: ");
                String searchTitle = scanner.nextLine();
                int found = Algorithms.searchBookTitle(availableBooks, searchTitle);
                if (found != -1) {
                    System.out.println("\n✓ Book found:");
                    System.out.println("  " + availableBooks[found]);
                } else {
                    System.out.println("\n✗ Book not found.");
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    private static void displayBooks(Book[] books) {
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    private static void placeOrder(Scanner scanner) {
        System.out.print("\nCustomer name: ");
        String name = scanner.nextLine();
        Order order = new Order(nextOrderId++, name, 5);

        System.out.println("Available Books:");
        for (int i = 0; i < availableBooks.length; i++) {
            System.out.println((i + 1) + ". " + availableBooks[i]);
        }

        System.out.print("How many books? ");
        int numBooks = scanner.nextInt();
        for (int i = 0; i < numBooks; i++) {
            System.out.print("Book number: ");
            int bookNum = scanner.nextInt();
            if (bookNum >= 1 && bookNum <= availableBooks.length) {
                order.addBook(availableBooks[bookNum - 1]);
            }
        }

        if (queue.enqueue(order)) {
            System.out.println("\n✓ Order #" + order.getOrderId() + " placed!");
            System.out.println("Total Price: $" + String.format("%.2f", order.getTotalPrice()));
        }
    }

    private static void processOrder() {
        if (queue.isEmpty()) {
            System.out.println("\nNo orders!");
            return;
        }

        Order order = queue.dequeue();
        System.out.println("\nProcessing Order #" + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Total Price: $" + String.format("%.2f", order.getTotalPrice()));

        Book[] books = order.getBooks();
        System.out.print("Books before sorting: ");
        for (Book b : books) {
            System.out.print(b.getTitle() + " ");
        }

        Algorithms.insertionSort(books);
        order.setBooks(books);

        System.out.print("\nBooks after sorting: ");
        for (Book b : books) {
            System.out.print(b.getTitle() + " ");
        }
        System.out.println();

        System.out.println("\nOrder Details:");
        System.out.println("Order ID: #" + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Total Price: $" + String.format("%.2f", order.getTotalPrice()));
        System.out.println("Books ordered:");
        for (Book b : books) {
            System.out.println("  - " + b.getTitle() + " by " + b.getAuthor() + " - $" + String.format("%.2f", b.getPrice()));
        }

        processedOrders[orderCount++] = order;
        System.out.println("\n✓ Order processed.");
    }

    private static void searchOrder(Scanner scanner) {
        if (orderCount == 0) {
            System.out.println("\nNo processed orders!");
            return;
        }

        System.out.print("\nOrder ID: ");
        int targetId = scanner.nextInt();

        Order[] ordersToSearch = new Order[orderCount];
        for (int i = 0; i < orderCount; i++) {
            ordersToSearch[i] = processedOrders[i];
        }
        Algorithms.sortOrders(ordersToSearch);

        int found = Algorithms.binarySearch(ordersToSearch, targetId);
        if (found != -1) {
            Order foundOrder = ordersToSearch[found];
            System.out.println("\n✓ Order #" + targetId + " found!");
            System.out.println("\nOrder Details:");
            System.out.println("Order ID: #" + foundOrder.getOrderId());
            System.out.println("Customer: " + foundOrder.getCustomerName());
            System.out.println("Total Price: $" + String.format("%.2f", foundOrder.getTotalPrice()));
            System.out.println("Books ordered:");
            Book[] books = foundOrder.getBooks();
            for (Book b : books) {
                System.out.println("  - " + b.getTitle() + " by " + b.getAuthor() + " - $" + String.format("%.2f", b.getPrice()));
            }
        } else {
            System.out.println("\n✗ Not found.");
        }
    }
}
