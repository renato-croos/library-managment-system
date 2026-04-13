package lk.wonka.library_managment_system.model;

import jakarta.persistence.OneToOne;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Data
public class BookIssue {

    private Long id;
    private String issuedPersonName;
    private LocalDate issuedDate;
    private LocalDate returnDate;


    @OneToOne
    private Book book;
}
