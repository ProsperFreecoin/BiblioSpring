package freecoin.prosper.biblio_app.Mappel;

import ch.qos.logback.core.model.ComponentModel;
import freecoin.prosper.biblio_app.Dto.UserDto;
import freecoin.prosper.biblio_app.Modele.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto userToUserDto(User user);//Conversion d'un user en UserDto
    User userDtoToUser(UserDto userDto);//Conversion d'un userDto en un User

}
