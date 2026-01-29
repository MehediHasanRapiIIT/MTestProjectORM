package com.leads.microcube.testproject.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "MD_ADDRESS_RAFI")
@IdClass(AddressDetails.AddressId.class)
public class AddressDetails {

    @Id
    @Column(name = "CLIENT_ID")
    private Long clientId;

    @Id
    @Column(name = "ADDR_TYPE_ID")
    private Long addressTypeId;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "COUNTRY_ID")
    private Long countryId;

    @Column(name = "DIVISION_ID")
    private Long divisionId;

    @Column(name = "DISTRICT_ID")
    private Long districtId;

    @Column(name = "THANA_ID")
    private Long thanaId;

    @Column(name = "CITY")
    private String city;

    @Column(name = "ZIP_CODE")
    private String zipCode;

    @Column(name = "MOBILE_NO")
    private String mobileNo;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "RECORD_USER_ID")
    private String recordUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("clientId")
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    public AddressDetails() {
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getAddressTypeId() {
        return addressTypeId;
    }

    public void setAddressTypeId(Long addressTypeId) {
        this.addressTypeId = addressTypeId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }

    public Long getDivisionId() {
        return divisionId;
    }

    public void setDivisionId(Long divisionId) {
        this.divisionId = divisionId;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }

    public Long getThanaId() {
        return thanaId;
    }

    public void setThanaId(Long thanaId) {
        this.thanaId = thanaId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRecordUserId() {
        return recordUserId;
    }

    public void setRecordUserId(String recordUserId) {
        this.recordUserId = recordUserId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public static class AddressId implements Serializable {
        private Long clientId;
        private Long addressTypeId;

        public AddressId() {
        }

        public AddressId(Long clientId, Long addressTypeId) {
            this.clientId = clientId;
            this.addressTypeId = addressTypeId;
        }

        public Long getClientId() {
            return clientId;
        }

        public void setClientId(Long clientId) {
            this.clientId = clientId;
        }

        public Long getAddressTypeId() {
            return addressTypeId;
        }

        public void setAddressTypeId(Long addressTypeId) {
            this.addressTypeId = addressTypeId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (o == null || getClass() != o.getClass())
                return false;
            AddressId addressId = (AddressId) o;
            return Objects.equals(clientId, addressId.clientId)
                    && Objects.equals(addressTypeId, addressId.addressTypeId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(clientId, addressTypeId);
        }
    }
}
