package freecoin.prosper.biblio_app.Repository;

import freecoin.prosper.biblio_app.Modele.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

}
