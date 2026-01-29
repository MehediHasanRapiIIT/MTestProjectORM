package com.leads.microcube.testproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "MD_ADDR_TYPE_MEHEDI")
public class AddressType {

    @Id
    @Column(name = "ADDR_TYPE_ID")
    private Long addressTypeId;

    @Column(name = "ADDR_TYPE_NM")
    private String addressTypeName;

    public AddressType() {
    }

    public AddressType(Long addressTypeId, String addressTypeName) {
        this.addressTypeId = addressTypeId;
        this.addressTypeName = addressTypeName;
    }

    public Long getAddressTypeId() {
        return addressTypeId;
    }

    public void setAddressTypeId(Long addressTypeId) {
        this.addressTypeId = addressTypeId;
    }

    public String getAddressTypeName() {
        return addressTypeName;
    }

    public void setAddressTypeName(String addressTypeName) {
        this.addressTypeName = addressTypeName;
    }
}
