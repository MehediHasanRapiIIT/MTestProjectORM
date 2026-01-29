package com.leads.microcube.testproject.mapper;

import com.leads.microcube.testproject.entity.*;
import com.leads.microcube.testproject.query.*;
import org.springframework.stereotype.Component;

@Component
public class LookupMapper {

    public CountryDTO toCountryDTO(Country country) {
        if (country == null)
            return null;
        return new CountryDTO(country.getCountryId(), country.getCountryName());
    }

    public DivisionDTO toDivisionDTO(Division division) {
        if (division == null)
            return null;
        return new DivisionDTO(division.getDivisionId(), division.getDivisionName(), division.getCountryId());
    }

    public DistrictDTO toDistrictDTO(District district) {
        if (district == null)
            return null;
        return new DistrictDTO(district.getDistrictId(), district.getDistrictName(), district.getDivisionId());
    }

    public ThanaDTO toThanaDTO(Thana thana) {
        if (thana == null)
            return null;
        return new ThanaDTO(thana.getThanaId(), thana.getThanaName(), thana.getDistrictId());
    }

    public AddressTypeDTO toAddressTypeDTO(AddressType addressType) {
        if (addressType == null)
            return null;
        return new AddressTypeDTO(addressType.getAddressTypeId(), addressType.getAddressTypeName());
    }
}
