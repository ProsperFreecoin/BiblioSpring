package freecoin.prosper.biblio_app.Dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookDto {

    private long id;
    private String title;
    private Integer nbrDisponible;
    private Integer nbrTotal;
}
