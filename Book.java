import java.lang.Cloneable;
import java.util.ArrayList;
import java.util.List;

public abstract class Book implements Cloneable {
    private String title;
    private String author;
    private List<String> chapters;
    public Book(String title, String author, List<String> chapters) {
        this.title = title;
        this.author = author;
        this.chapters = chapters;
    }

    public String getTitle() {
        return this.title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return this.author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public List<String> getChapters() {
        return this.chapters;
    }
    public void setChapters(List<String> chapters) {
        this.chapters = chapters;
    }
    @Override
    public Object clone() {
        return super.clone();
    }
    @Override
    public void printBook() {
        System.out.println(this.title);
        System.out.println(this.author);
        System.out.println(this.chapters);
    }
    
}

class BookShallowCopy extends Book {

    public BookShallowCopy(String title, String author, List<String> chapters) {
        super(title, author, chapters);
    }

    @Override
    public BookShallowCopy clone() {
        return (BookShallowCopy) super.clone();
    }
}

class BookDeepCopy extends Book {

    public BookDeepCopy(String title, String author, List<String> chapters) {
        super(title, author, chapters);
    }

    @Override
    public Object clone() {
        BookDeepCopy copyBook = (BookDeepCopy) super.clone();
        copyBook.chapters = new ArrayList<>(this.chapters);
        return copyBook;

    }
}

public void main(String[] args) {
    List<String> originalChapters = {"a","b","c","d","e","f"};
    BookShallowCopy shallowOriginal = new BookShallowCopy("BookShallow", "Ada Yang", originalChapters);
    BookShallowCopy shallowClone = shallowOriginal.clone();
    List<String> changedChapters = {"1","2","3","4","5","6"};
    shallowOriginal.setChapters(changedChapters);


    List<String> originalChapters1 = {"a","b","c","d","e","f"};
    BookShallowCopy deepOriginal = new BookDeepCopy("BookDeep", "Ada Yang", originalChapters);
    BookShallowCopy deepClone = deepOriginal.clone();
    List<String> changedChapters1 = {"1","2","3","4","5","6"};
    deepOriginal.setChapters(changedChapters);
}

