package edu.bbte.idde.snim2308.mapper;

import edu.bbte.idde.snim2308.dto.UserDTO;
import edu.bbte.idde.snim2308.dto.UserInputDTO;
import edu.bbte.idde.snim2308.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserInputDTO userInputDTO) {
        User user = new User();
        user.setName(userInputDTO.getName());
        user.setEmail(userInputDTO.getEmail());
        return user;
    }

    public UserDTO toDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        return userDTO;
    }
}
