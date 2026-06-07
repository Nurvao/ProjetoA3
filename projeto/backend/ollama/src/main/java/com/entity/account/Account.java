package com.entity.account;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_links")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String url;

    private String status;

    private Integer risco;

    @Column(columnDefinition = "TEXT")
    private String analiseIA;

    public Account() {
    }

    public Account(String url, String status, Integer risco, String analiseIA) {
        this.url = url;
        this.status = status;
        this.risco = risco;
        this.analiseIA = analiseIA;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getRisco() {
        return risco;
    }

    public void setRisco(Integer risco) {
        this.risco = risco;
    }

    public String getAnaliseIA() {
        return analiseIA;
    }

    public void setAnaliseIA(String analiseIA) {
        this.analiseIA = analiseIA;
    }
}