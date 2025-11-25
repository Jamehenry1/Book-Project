package org.acme.core.ports;

// I need to get Book.java information for the Book class
import org.acme.core.domain.Book;
import java.util.List;


// this port interface tells what is needed when
// implementing it 
public interface BookRepository {
    Book add(Book book);
    List<Book> getAll();
}