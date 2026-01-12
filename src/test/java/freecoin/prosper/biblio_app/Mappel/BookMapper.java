package freecoin.prosper.biblio_app.Mappel;

import freecoin.prosper.biblio_app.Dto.BookDto;
import freecoin.prosper.biblio_app.Modele.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto bookToBookDto(Book book); //Convertion d'un book en bookDto
    Book bookDtoToBook(BookDto bookDto);//Conversion d'un bookDto en book
}
