import java.util.ArrayList;
import java.util.List;

public class Recommendation
        implements Cloneable {

    private String targetAudience;

    private List<Book> books;

    public Recommendation(
            String targetAudience) {

        this.targetAudience =
                targetAudience;

        this.books =
                new ArrayList<>();
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(
            String targetAudience) {

        this.targetAudience =
                targetAudience;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public Recommendation clone() {

        Recommendation copy =
                new Recommendation(
                        targetAudience
                );

        for(Book book : books) {

            copy.addBook(
                    book.clone()
            );
        }

        return copy;
    }

    @Override
    public String toString() {

        StringBuilder builder =
                new StringBuilder();

        builder.append(
                        "Target Audience: "
                ).append(targetAudience)
                .append("\n");

        for(Book book : books) {

            builder.append(" - ")
                    .append(book)
                    .append("\n");
        }

        return builder.toString();
    }
}
