package model;

import java.sql.Date;
import java.sql.Time;

public class Reserva {
    private int id;
    private Date dataReserva;
    private Time horaInicio;
    private Time horaFim;
    private int salaId;
    private int userId;

    public Reserva(Date dataReserva, Time horaInicio, Time horaFim, int salaId, int userId) {
        this.dataReserva = dataReserva;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.salaId = salaId;
        this.userId = userId;
    }

    public int getId() { return id; }
    public Date getDataReserva() { return dataReserva; }
    public Time getHoraInicio() { return horaInicio; }
    public Time getHoraFim() { return horaFim; }
    public int getSalaId() { return salaId; }
    public int getUserId() { return userId; }
}
