package com.Library.Book;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class AllBooks {
    @GetMapping("/AllBooks")
    public List<Book> ReturnBooks() {
        return List.of(
                new Book(1, "Beauty:", "Samer", 22),
                new Book(2, "Beahkk:", "Gabr", 92),
                new Book(3, "UURU:", "Miad", 12)
        );

    }

    @GetMapping("/BookId/{Id}")
    public Book getBookById(@PathVariable int Id) {
        for (Book book : ReturnBooks()) {
            if (book.getId() == Id) {
                return book;
            }
        }
        return null;
    }
}

