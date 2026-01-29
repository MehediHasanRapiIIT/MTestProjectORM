package com.leads.microcube.testproject.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MREG_CLIENT_RAFI")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "client_seq")
    @SequenceGenerator(name = "client_seq", sequenceName = "SEQ_MREG_CLIENT_RAFI", allocationSize = 1)
    @Column(name = "CLIENT_ID")
    private Long clientId;

    @Column(name = "CLIENT_NAME", nullable = false)
    private String clientName;

    @Column(name = "RECORD_USER_ID")
    private String recordUserId;

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private ClientDetails clientDetails;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private java.util.List<AddressDetails> addresses = new java.util.ArrayList<>();

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private java.util.List<AccountDetails> accounts = new java.util.ArrayList<>();

    public Client() {
    }

    public Client(Long clientId, String clientName, String recordUserId) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.recordUserId = recordUserId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getRecordUserId() {
        return recordUserId;
    }

    public void setRecordUserId(String recordUserId) {
        this.recordUserId = recordUserId;
    }

    public ClientDetails getClientDetails() {
        return clientDetails;
    }

    public void setClientDetails(ClientDetails clientDetails) {
        this.clientDetails = clientDetails;
    }

    public java.util.List<AddressDetails> getAddresses() {
        return addresses;
    }

    public void setAddresses(java.util.List<AddressDetails> addresses) {
        this.addresses = addresses;
    }

    public java.util.List<AccountDetails> getAccounts() {
        return accounts;
    }

    public void setAccounts(java.util.List<AccountDetails> accounts) {
        this.accounts = accounts;
    }
}
