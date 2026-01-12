package freecoin.prosper.biblio_app.Dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;
//Les dto c'est pour eviter de transferer ou de laisser visible les infos sensibles(mot de passes et autres)


@Data
@Builder //Pour créer le dto quand on en aura besoin
public class UserDto {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String phoneNumber;

}
