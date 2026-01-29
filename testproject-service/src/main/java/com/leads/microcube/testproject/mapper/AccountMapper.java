package com.leads.microcube.testproject.mapper;

import com.leads.microcube.testproject.command.AccountCommand;
import com.leads.microcube.testproject.entity.AccountDetails;
import com.leads.microcube.testproject.query.AccountQuery;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountDetails toEntity(AccountCommand command, Long clientId) {
        if (command == null)
            return null;
        AccountDetails entity = new AccountDetails();
        entity.setOfficeId(command.getOfficeId());
        entity.setAccountTitle(command.getAccountTitle());
        entity.setAccountOpenDate(command.getAccountOpenDate());
        entity.setEffectiveDate(command.getEffectiveDate());
        entity.setExpiryDate(command.getExpiryDate());
        entity.setLimitAmount(command.getLimitAmount());
        entity.setEntityId(command.getEntityId() != null ? command.getEntityId() : "C");
        entity.setRecordUserId("SYSTEM");
        return entity;
    }

    public AccountQuery toQuery(AccountDetails entity) {
        if (entity == null)
            return null;
        AccountQuery query = new AccountQuery();
        query.setOfficeId(entity.getOfficeId());
        query.setAccountSerial(entity.getAccountSerial());
        query.setAccountNumber(entity.getAccountNumber());
        query.setAccountTitle(entity.getAccountTitle());
        query.setAccountOpenDate(entity.getAccountOpenDate());
        query.setEffectiveDate(entity.getEffectiveDate());
        query.setExpiryDate(entity.getExpiryDate());
        query.setLimitAmount(entity.getLimitAmount());
        query.setEntityId(entity.getEntityId());
        return query;
    }
}
