package co.sena.cimm.adso.saludboyaca.dto;

import java.time.LocalTime;


public class Horario {
    
private int id;
    private int idMedico;       // referencia a usuarios.id (rol MEDICO)
    private int diaSemana;      // 1=Lunes, 2=Martes, ..., 7=Domingo
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private int maxCitas;

    public Horario() {}

    public Horario(int id, int idMedico, int diaSemana, LocalTime horaInicio, LocalTime horaFin, int maxCitas) {
        this.id = id;
        this.idMedico = idMedico;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.maxCitas = maxCitas;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdMedico() { return idMedico; }
    public void setIdMedico(int idMedico) { this.idMedico = idMedico; }
    public int getDiaSemana() { return diaSemana; }
    public void setDiaSemana(int diaSemana) { this.diaSemana = diaSemana; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
    public int getMaxCitas() { return maxCitas; }
    public void setMaxCitas(int maxCitas) { this.maxCitas = maxCitas; }

    // Método para obtener el nombre del día en texto (útil en vistas)
    public String getNombreDia() {
        switch (diaSemana) {
            case 1: return "Lunes";
            case 2: return "Martes";
            case 3: return "Miércoles";
            case 4: return "Jueves";
            case 5: return "Viernes";
            case 6: return "Sábado";
            case 7: return "Domingo";
            default: return "";
        }
    }
}
