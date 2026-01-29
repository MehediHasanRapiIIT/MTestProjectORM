package com.leads.microcube.testproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "MD_DIVISION_RAFI")
public class Division {

    @Id
    @Column(name = "DIVISION_ID")
    private Long divisionId;

    @Column(name = "DIVISION_NAME")
    private String divisionName;

    @Column(name = "COUNTRY_ID")
    private Long countryId;

    public Division() {
    }

    public Division(Long divisionId, String divisionName, Long countryId) {
        this.divisionId = divisionId;
        this.divisionName = divisionName;
        this.countryId = countryId;
    }

    public Long getDivisionId() {
        return divisionId;
    }

    public void setDivisionId(Long divisionId) {
        this.divisionId = divisionId;
    }

    public String getDivisionName() {
        return divisionName;
    }

    public void setDivisionName(String divisionName) {
        this.divisionName = divisionName;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }
}
