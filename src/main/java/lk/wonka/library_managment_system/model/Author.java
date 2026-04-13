package lk.wonka.library_managment_system.model;

import jakarta.persistence.ManyToMany;
import lombok.Data;

import java.util.List;

@Data
public class Author {

    private Long id;
    private String firstName;
    private String lastName;



    @ManyToMany
    private List<Book> books;
}
