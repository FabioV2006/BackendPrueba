package pe.edu.upc.demoExamenPC2.entiities;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "Serie")
public class Serie {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int idSerie;

@Column(name = "titleSerie",length = 60, nullable = false)
private String titleSerie;

@Column(name = "sinopsisSerie",length = 200, nullable = false)
private String sinopsisSerie;

@Column(name = "timeStartSerie", nullable = false)
private LocalTime timeStartSerie;

@Column(name = "timeEndtSerie", nullable = false)
private LocalTime timeEndtSerie;

@Column(name = "daySerie",length = 35, nullable = false)
private String daySerie;

@Column(name = "genderSerie",nullable = false)
private String genderSerie;

    public Serie() {
    }

    public Serie(int idSerie, String titleSerie, String sinopsisSerie, LocalTime timeStartSerie, LocalTime timeEndtSerie, String daySerie, String genderSerie) {
        this.idSerie = idSerie;
        this.titleSerie = titleSerie;
        this.sinopsisSerie = sinopsisSerie;
        this.timeStartSerie = timeStartSerie;
        this.timeEndtSerie = timeEndtSerie;
        this.daySerie = daySerie;
        this.genderSerie = genderSerie;
    }

    public int getIdSerie() {
        return idSerie;
    }

    public void setIdSerie(int idSerie) {
        this.idSerie = idSerie;
    }

    public String getTitleSerie() {
        return titleSerie;
    }

    public void setTitleSerie(String titleSerie) {
        this.titleSerie = titleSerie;
    }

    public String getSinopsisSerie() {
        return sinopsisSerie;
    }

    public void setSinopsisSerie(String sinopsisSerie) {
        this.sinopsisSerie = sinopsisSerie;
    }

    public LocalTime getTimeStartSerie() {
        return timeStartSerie;
    }

    public void setTimeStartSerie(LocalTime timeStartSerie) {
        this.timeStartSerie = timeStartSerie;
    }

    public LocalTime getTimeEndtSerie() {
        return timeEndtSerie;
    }

    public void setTimeEndtSerie(LocalTime timeEndtSerie) {
        this.timeEndtSerie = timeEndtSerie;
    }

    public String getDaySerie() {
        return daySerie;
    }

    public void setDaySerie(String daySerie) {
        this.daySerie = daySerie;
    }

    public String getGenderSerie() {
        return genderSerie;
    }

    public void setGenderSerie(String genderSerie) {
        this.genderSerie = genderSerie;
    }
}
