package freecoin.prosper.biblio_app.Services.anp;

import freecoin.prosper.biblio_app.Dto.BookDto;
import freecoin.prosper.biblio_app.Services.Interfaces.BookService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service //Pour dire que c'est une classe service(contient la logique metier)
@Transactional //Les methodes de cette classe seront executés comme transaction dans la BD
public class BookServiceAnp implements BookService {
    @Override
    public BookDto createBook(BookDto bookDto) {
        return null;
    }

    @Override
    public List<BookDto> findAllBooks() {
        return List.of();
    }

    @Override
    public Optional<BookDto> findBookById(Long bookId) {
        return Optional.empty();
    }

    @Override
    public BookDto updateBook(BookDto bookDto) {
        return null;
    }

    @Override
    public String deleteBookById(Long bookId) {
        return "";
    }

    @Override
    public String deleteAllBooks() {
        return "";
    }
}
