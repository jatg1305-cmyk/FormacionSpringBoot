package com.muerte.lenta.mapper;

import com.muerte.lenta.dto.UserDTO;
import com.muerte.lenta.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {


    @Mapping(source = "documentNumber", target = "documento")

    UserDTO mapToDto(User model);

    @Mapping(source = "documento", target = "documentNumber")

    User mapToModel(UserDTO dto);


}
