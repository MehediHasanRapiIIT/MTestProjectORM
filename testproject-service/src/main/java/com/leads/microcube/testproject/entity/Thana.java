package com.leads.microcube.testproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "MD_THANA_RAFI")
public class Thana {

    @Id
    @Column(name = "THANA_ID")
    private Long thanaId;

    @Column(name = "THANA_NAME")
    private String thanaName;

    @Column(name = "DISTRICT_ID")
    private Long districtId;

    public Thana() {
    }

    public Thana(Long thanaId, String thanaName, Long districtId) {
        this.thanaId = thanaId;
        this.thanaName = thanaName;
        this.districtId = districtId;
    }

    public Long getThanaId() {
        return thanaId;
    }

    public void setThanaId(Long thanaId) {
        this.thanaId = thanaId;
    }

    public String getThanaName() {
        return thanaName;
    }

    public void setThanaName(String thanaName) {
        this.thanaName = thanaName;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }
}
