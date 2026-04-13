package lk.wonka.library_managment_system.model;

import jakarta.persistence.ManyToMany;
import lombok.Data;

import java.time.Year;
import java.util.List;

@Data
public class Book {

    private Long id;
    private String title;
    private Year year;




    @ManyToMany
    private List<Author> authors;

}
