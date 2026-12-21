package library.factory;

import library.model.ArtificialIntelligenceBook;
import library.model.Book;
import library.model.ManagementBook;
import library.model.SoftwareEngineeringBook;

/**
 * Pattern 2/5 - Factory Pattern:
 * Creates Book objects according to the selected book category.
 */
public class BookFactory {

    public static Book createBook(String category, String id, String title, String author) {
        if (category == null || id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            throw new IllegalArgumentException("All book fields (ID, Title, Author, Category) are required.");
        }

        switch (category.trim().toLowerCase()) {
            case "software engineering":
            case "se":
                return new SoftwareEngineeringBook(id, title, author);
            case "management":
            case "mgmt":
                return new ManagementBook(id, title, author);
            case "artificial intelligence":
            case "ai":
                return new ArtificialIntelligenceBook(id, title, author);
            default:
                throw new IllegalArgumentException("Unsupported book category: " + category);
        }
    }
}
