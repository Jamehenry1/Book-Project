package org.acme.adapters.api;

import org.acme.core.domain.Book;
import org.acme.core.ports.BookRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/books")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BookResource {

    @Inject
    BookRepository repository;

    @POST
    public Book add(Book book){
        return repository.add(book);
    }

    @GET 
    public List<Book> getAll(){
        return repository.getAll();
    }

    

}