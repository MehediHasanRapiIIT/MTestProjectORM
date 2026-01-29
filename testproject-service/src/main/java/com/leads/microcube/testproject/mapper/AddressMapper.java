package com.leads.microcube.testproject.mapper;

import com.leads.microcube.testproject.command.AddressCommand;
import com.leads.microcube.testproject.entity.AddressDetails;
import com.leads.microcube.testproject.query.AddressQuery;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressDetails toEntity(AddressCommand command, Long clientId) {
        if (command == null)
            return null;
        AddressDetails entity = new AddressDetails();
        entity.setClientId(clientId);
        entity.setAddress(command.getAddress());
        entity.setAddressTypeId(command.getAddressTypeId());
        entity.setCountryId(command.getCountryId());
        entity.setDivisionId(command.getDivisionId());
        entity.setDistrictId(command.getDistrictId());
        entity.setThanaId(command.getThanaId());
        entity.setCity(command.getCity());
        entity.setZipCode(command.getZipCode());
        entity.setMobileNo(command.getMobileNo());
        entity.setEmail(command.getEmail());
        entity.setRecordUserId("SYSTEM");
        return entity;
    }

    public AddressQuery toQuery(AddressDetails entity) {
        if (entity == null)
            return null;
        AddressQuery query = new AddressQuery();
        query.setAddress(entity.getAddress());
        query.setAddressTypeId(entity.getAddressTypeId());
        query.setCountryId(entity.getCountryId());
        query.setDivisionId(entity.getDivisionId());
        query.setDistrictId(entity.getDistrictId());
        query.setThanaId(entity.getThanaId());
        query.setCity(entity.getCity());
        query.setZipCode(entity.getZipCode());
        query.setMobileNo(entity.getMobileNo());
        query.setEmail(entity.getEmail());
        return query;
    }
}
