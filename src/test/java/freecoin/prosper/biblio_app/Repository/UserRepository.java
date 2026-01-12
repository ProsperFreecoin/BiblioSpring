package freecoin.prosper.biblio_app.Repository;

import freecoin.prosper.biblio_app.Modele.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//Repository est une interface qui sert à communiquer avec la BD sans ecrire de requete
//JpaRepository prend en parametre le nom de l'entité à créer et le type de l'id
public interface UserRepository extends JpaRepository<User, Long> {

    //
    Optional<User> findByEmail(String email);
}
