interface Readable {
    void read();
}

interface Writable {
    void write();
}

class Book implements Readable, Writable {
    private String title;

    public Book(String title) {
        this.title = title;
    }

    @Override
    public void read() {
        System.out.println("Reading the book: " + title);
    }

    @Override
    public void write() {
        System.out.println("Writing notes in the book: " + title);
    }
}

public class Task11 {
    public static void main(String[] args) {
        Book myBook = new Book("Object-Oriented Programming");
        
        myBook.read();
        myBook.write();
    }
}
