package com.leads.microcube.testproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "MD_DISTRICT_RAFI")
public class District {

    @Id
    @Column(name = "DISTRICT_ID")
    private Long districtId;

    @Column(name = "DISTRICT_NAME")
    private String districtName;

    @Column(name = "DIVISION_ID")
    private Long divisionId;

    public District() {
    }

    public District(Long districtId, String districtName, Long divisionId) {
        this.districtId = districtId;
        this.districtName = districtName;
        this.divisionId = divisionId;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public Long getDivisionId() {
        return divisionId;
    }

    public void setDivisionId(Long divisionId) {
        this.divisionId = divisionId;
    }
}
