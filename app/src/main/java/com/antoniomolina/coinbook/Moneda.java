package com.antoniomolina.coinbook;

public class Moneda {
    private Long id;
    private String denominacion;
    private Integer anio;
    private Integer anioAcunacion;
    private String marcaAcunacion;
    private String descripcion;
    private String pais;
    private String emisor;
    private String metal;
    private Double pesoG;
    private Double diametroMm;

    public Long getId() {
        return id;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public Integer getAnio() {
        return anio;
    }

    public Integer getAnioAcunacion() {
        return anioAcunacion;
    }

    public String getMarcaAcunacion() {
        return marcaAcunacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPais() {
        return pais;
    }

    public String getEmisor() {
        return emisor;
    }

    public String getMetal() {
        return metal;
    }

    public Double getPesoG() {
        return pesoG;
    }

    public Double getDiametroMm() {
        return diametroMm;
    }

    public String getCeca() {
        return ceca;
    }

    public String getReferencia() {
        return referencia;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public String getNotas() {
        return notas;
    }

    private String ceca;
    private String referencia;
    private String fotoUrl;
    private String notas;

}
