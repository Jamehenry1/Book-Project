// package org.acme.adapters.persistence;

// import org.acme.core.domain.Book;
// import org.acme.core.ports.BookRepository;
// import jakarta.enterprise.context.ApplicationScoped;

// import java.util.ArrayList;
// import java.util.List;
// import java.util.UUID;


// @ApplicationScoped
// public class InMemoryBookRepository implements BookRepository {

//     private final List<Book> books = new ArrayList<>();

//     @Override
//     public Book add(Book book){
//         book.setID(UUID.randomUUID().toString());
//         books.add(book);
//         return book;
//     }

//     @Override
//     public List<Book> getAll(){
//         return books;
//     }
// }