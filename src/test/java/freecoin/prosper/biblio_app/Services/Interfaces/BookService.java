package freecoin.prosper.biblio_app.Services.Interfaces;

import freecoin.prosper.biblio_app.Dto.BookDto;

import java.util.List;
import java.util.Optional;

//Service : classe qui contient la logique metier(utilise les repository pour acceder aux données)
//Ecriture des differents services dans ces classes du package interfaces
public interface BookService {
    BookDto createBook(BookDto bookDto);//Création d'un livre
    List<BookDto> findAllBooks();//Recuperation de la liste nos livre
    Optional<BookDto> findBookById(Long bookId); //Recherche d'un livre par son Id
    BookDto updateBook(BookDto bookDto); //Mise à jour d'un livre
    String deleteBookById(Long bookId); //Suppression d'un livre par son id
    String deleteAllBooks(); //Suppression de tous les livres
}
