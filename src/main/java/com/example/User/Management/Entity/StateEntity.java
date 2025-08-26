package com.example.User.Management.Entity;

import jakarta.persistence.*;



@Table(name = "state_master")
@Entity
public class StateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer stateId;

    private String stateName;

    @ManyToOne
    @JoinColumn(name ="country_id")
    private CountryEntity country;

    public Integer getStateId() {
        return stateId;
    }

    public void setStateId(Integer stateId) {
        this.stateId = stateId;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public CountryEntity getCountry() {
        return country;
    }

    public void setCountry(CountryEntity country) {
        this.country = country;
    }
}
