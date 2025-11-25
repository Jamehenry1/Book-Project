package org.acme.adapters.persistence;

import org.acme.core.ports.BookRepository;
import org.acme.core.domain.Book;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
// import jakarta.enterprise.inject.Alternative;
// import jakarta.annotation.Priority;

import java.util.List;
import java.util.stream.Collectors;


@ApplicationScoped
public class Postgres implements BookRepository {
    @Inject
    EntityManager em;

    @Transactional
    @Override
    public Book add(Book book) {
        BookEntity entity = new BookEntity();
        entity.title = book.getTitle();
        entity.author = book.getAuthor();

        em.persist(entity);

        book.id = entity.id;
        return book;
    }

    @Override
    public List<Book> getAll() {
        return em.createQuery("SELECT b FROM BookEntity b", BookEntity.class)
                .getResultList()
                .stream()
                .map(e -> {
                    Book b = new Book(e.title, e.author);
                    b.setID(e.id);
                    return b;
                })
                .collect(Collectors.toList());
    }
}

