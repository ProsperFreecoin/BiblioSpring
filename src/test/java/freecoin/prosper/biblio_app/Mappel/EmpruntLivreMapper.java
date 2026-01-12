package freecoin.prosper.biblio_app.Mappel;

import freecoin.prosper.biblio_app.Dto.EmpruntLivreDto;
import freecoin.prosper.biblio_app.Modele.EmpruntLivre;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpruntLivreMapper {
    EmpruntLivreDto EmpruntLivreToEmpruntLivreDto(EmpruntLivre empruntLivre);
    EmpruntLivre EmpruntLivreDtoToEmpruntLivre(EmpruntLivreDto empruntLivre);
}
