package com.leads.microcube.testproject.implementation;

import com.leads.microcube.testproject.contract.LookupService;
import com.leads.microcube.testproject.mapper.LookupMapper;
import com.leads.microcube.testproject.query.*;
import com.leads.microcube.testproject.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LookupServiceImpl implements LookupService {
  private final CountryRepository countryRepository;
  private final DivisionRepository divisionRepository;
  private final DistrictRepository districtRepository;
  private final ThanaRepository thanaRepository;
  private final AddressTypeRepository addressTypeRepository;
  private final LookupMapper lookupMapper;

  public LookupServiceImpl(
      CountryRepository countryRepository,
      DivisionRepository divisionRepository,
      DistrictRepository districtRepository,
      ThanaRepository thanaRepository,
      AddressTypeRepository addressTypeRepository,
      LookupMapper lookupMapper) {
    this.countryRepository = countryRepository;
    this.divisionRepository = divisionRepository;
    this.districtRepository = districtRepository;
    this.thanaRepository = thanaRepository;
    this.addressTypeRepository = addressTypeRepository;
    this.lookupMapper = lookupMapper;
  }

  @Override
  public List<CountryDTO> getAllCountries() {
    return countryRepository.findAll().stream()
        .map(lookupMapper::toCountryDTO)
        .collect(Collectors.toList());
  }

  @Override
  public List<DivisionDTO> getDivisionsByCountry(Long countryId) {
    return divisionRepository.findByCountryId(countryId).stream()
        .map(lookupMapper::toDivisionDTO)
        .collect(Collectors.toList());
  }

  @Override
  public List<DistrictDTO> getDistrictsByDivision(Long divisionId) {
    return districtRepository.findByDivisionId(divisionId).stream()
        .map(lookupMapper::toDistrictDTO)
        .collect(Collectors.toList());
  }

  @Override
  public List<ThanaDTO> getThanasByDistrict(Long districtId) {
    return thanaRepository.findByDistrictId(districtId).stream()
        .map(lookupMapper::toThanaDTO)
        .collect(Collectors.toList());
  }

  @Override
  public List<AddressTypeDTO> getAllAddressTypes() {
    return addressTypeRepository.findAll().stream()
        .map(lookupMapper::toAddressTypeDTO)
        .collect(Collectors.toList());
  }
}
