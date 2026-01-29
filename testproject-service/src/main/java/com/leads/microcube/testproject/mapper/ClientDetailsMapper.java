package com.leads.microcube.testproject.mapper;

import com.leads.microcube.testproject.command.ClientDetailsCommand;
import com.leads.microcube.testproject.entity.ClientDetails;
import com.leads.microcube.testproject.query.ClientDetailsQuery;
import org.springframework.stereotype.Component;

@Component
public class ClientDetailsMapper {

    public ClientDetails toEntity(ClientDetailsCommand command, Long clientId) {
        if (command == null)
            return null;
        ClientDetails entity = new ClientDetails();
        entity.setClientId(clientId);
        entity.setFatherName(command.getFatherName());
        entity.setMotherName(command.getMotherName());
        entity.setGender(command.getGender());
        entity.setDateOfBirth(command.getDateOfBirth());
        entity.setMaritalStatus(command.getMaritalStatus());
        entity.setSpouseName(command.getSpouseName());
        entity.setNid(command.getNid());
        entity.setRecordUserId("SYSTEM");
        return entity;
    }

    public ClientDetailsQuery toQuery(ClientDetails entity) {
        if (entity == null)
            return null;
        ClientDetailsQuery query = new ClientDetailsQuery();
        query.setFatherName(entity.getFatherName());
        query.setMotherName(entity.getMotherName());
        query.setGender(entity.getGender());
        query.setDateOfBirth(entity.getDateOfBirth());
        query.setMaritalStatus(entity.getMaritalStatus());
        query.setSpouseName(entity.getSpouseName());
        query.setNid(entity.getNid());
        return query;
    }
}
