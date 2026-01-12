package freecoin.prosper.biblio_app.Repository;

import freecoin.prosper.biblio_app.Modele.EmpruntLivre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmpruntLivreRepository extends JpaRepository<EmpruntLivre, Long> {

}
