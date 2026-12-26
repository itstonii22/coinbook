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

    private String ceca;
    private String referencia;
    private String fotoUrl;
    private String notas;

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


    @Override
    public String toString() {
        return "Moneda{" +
                "id=" + id +
                ", denominacion='" + denominacion + '\'' +
                ", anio=" + anio +
                ", anioAcunacion=" + anioAcunacion +
                ", marcaAcunacion='" + marcaAcunacion + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", pais='" + pais + '\'' +
                ", emisor='" + emisor + '\'' +
                ", metal='" + metal + '\'' +
                ", pesoG=" + pesoG +
                ", diametroMm=" + diametroMm +
                ", ceca='" + ceca + '\'' +
                ", referencia='" + referencia + '\'' +
                ", fotoUrl='" + fotoUrl + '\'' +
                ", notas='" + notas + '\'' +
                '}';
    }
}
