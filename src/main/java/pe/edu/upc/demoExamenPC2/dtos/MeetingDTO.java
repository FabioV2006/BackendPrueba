package pe.edu.upc.demoExamenPC2.dtos;


import java.time.LocalDate;
import java.time.LocalTime;

public class MeetingDTO {
    private int idMeeting;

    private String titleMeeting;

    private String descriptionMeeting;

    private LocalTime timeMeeting;

    private LocalDate dateMeeting;

    private String typeMeeting;

    private Boolean stateMeeting;

    public int getIdMeeting() {
        return idMeeting;
    }

    public void setIdMeeting(int idMeeting) {
        this.idMeeting = idMeeting;
    }

    public String getTitleMeeting() {
        return titleMeeting;
    }

    public void setTitleMeeting(String titleMeeting) {
        this.titleMeeting = titleMeeting;
    }

    public String getDescriptionMeeting() {
        return descriptionMeeting;
    }

    public void setDescriptionMeeting(String descriptionMeeting) {
        this.descriptionMeeting = descriptionMeeting;
    }

    public LocalTime getTimeMeeting() {
        return timeMeeting;
    }

    public void setTimeMeeting(LocalTime timeMeeting) {
        this.timeMeeting = timeMeeting;
    }

    public LocalDate getDateMeeting() {
        return dateMeeting;
    }

    public void setDateMeeting(LocalDate dateMeeting) {
        this.dateMeeting = dateMeeting;
    }

    public String getTypeMeeting() {
        return typeMeeting;
    }

    public void setTypeMeeting(String typeMeeting) {
        this.typeMeeting = typeMeeting;
    }

    public Boolean getStateMeeting() {
        return stateMeeting;
    }

    public void setStateMeeting(Boolean stateMeeting) {
        this.stateMeeting = stateMeeting;
    }
}
