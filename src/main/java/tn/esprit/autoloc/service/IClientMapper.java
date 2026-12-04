package tn.esprit.autoloc.service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import tn.esprit.autoloc.DTO.ClientDTO;
import tn.esprit.autoloc.Entities.Client;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IClientMapper {

    @Mapping(target = "name", source = "nom")
    ClientDTO convertToDto(Client client);

    @Mapping(target = "nom", source = "name")
    Client convertToEntity(ClientDTO clientDTO);
}
