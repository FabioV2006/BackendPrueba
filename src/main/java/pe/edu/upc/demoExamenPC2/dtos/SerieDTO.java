package pe.edu.upc.demoExamenPC2.dtos;

import java.time.LocalTime;

public class SerieDTO {
    private int idSerie;

    private String titleSerie;

    private String sinopsisSerie;

    private LocalTime timeStartSerie;

    private LocalTime timeEndtSerie;

    private String daySerie;

    private String genderSerie;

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
