package com.projeto.clima.entity;

import jakarta.persistence.*;

@Entity
public class PontoCritico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Double latitude;
    private Double longitude;
    private Boolean riscoAlagamento;

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Boolean getRiscoAlagamento() {
        return riscoAlagamento;
    }

    public void setRiscoAlagamento(Boolean riscoAlagamento) {
        this.riscoAlagamento = riscoAlagamento;
    }
}
