package freecoin.prosper.biblio_app.Repository;

import freecoin.prosper.biblio_app.Modele.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
