package com.leads.microcube.testproject.mapper;

import com.leads.microcube.testproject.entity.Client;
import com.leads.microcube.testproject.query.GetClientResponse;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public GetClientResponse toResponse(Client client) {
        if (client == null)
            return null;
        GetClientResponse response = new GetClientResponse();
        response.setClientId(client.getClientId());
        response.setClientName(client.getClientName());
        return response;
    }
}
