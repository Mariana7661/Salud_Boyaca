package co.sena.cimm.adso.saludboyaca.dto;

import java.sql.Timestamp;

public class OTPToken {
    private int id;
    private int idUsuario;
    private String codigo;
    private Timestamp fechaGen;
    private Timestamp expiraEn;
    private boolean usado;

    // Constructores, Getters y Setters
}