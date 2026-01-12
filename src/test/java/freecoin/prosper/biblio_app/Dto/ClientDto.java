package freecoin.prosper.biblio_app.Dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClientDto {
    private Long id;
    private String nom;
    private String email;
    private String phoneNumber;
}
