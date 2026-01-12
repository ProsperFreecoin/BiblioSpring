package freecoin.prosper.biblio_app.Dto;

import freecoin.prosper.biblio_app.Modele.Book;
import freecoin.prosper.biblio_app.Modele.Client;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class EmpruntLivreDto {

    private long id;
    private Date dateEmprunt;
    private Date dateRetourEstimer;
    private Date dateRetour;
    //Association entre Client et livre
    private Client client;
    private Book livre;
}
