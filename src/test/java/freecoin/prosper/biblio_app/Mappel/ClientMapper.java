package freecoin.prosper.biblio_app.Mappel;

import freecoin.prosper.biblio_app.Dto.ClientDto;
import freecoin.prosper.biblio_app.Modele.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDto clientToClientDto(Client client);
    Client clientDtoToClient(ClientDto clientDto);
}
