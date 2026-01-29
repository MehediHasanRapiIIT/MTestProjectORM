package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.entity.AddressDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressDetailsRepository extends JpaRepository<AddressDetails, AddressDetails.AddressId> {

  void deleteByClientIdAndAddressTypeId(Long clientId, Long addressTypeId);
}
