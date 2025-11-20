package pe.edu.upc.demoExamenPC2.entiities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Meeting")
public class Meeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMeeting;

    @Column(name = "titleMeeting",length = 60, nullable = false)
    private String titleMeeting;

    @Column(name = "descriptionMeeting",length = 200, nullable = false)
    private String descriptionMeeting;

    @Column(name = "timeMeeting", nullable = false)
    private LocalTime timeMeeting;

    @Column(name = "dateMeeting",nullable = false)
    private LocalDate dateMeeting;

    @Column(name = "typeMeeting",length = 35, nullable = false)
    private String typeMeeting;

    @Column(name = "stateMeeting",nullable = false)
    private Boolean stateMeeting;

    public Meeting() {
    }

    public Meeting(int idMeeting, String titleMeeting, String descriptionMeeting, LocalTime timeMeeting, LocalDate dateMeeting, String typeMeeting, Boolean stateMeeting) {
        this.idMeeting = idMeeting;
        this.titleMeeting = titleMeeting;
        this.descriptionMeeting = descriptionMeeting;
        this.timeMeeting = timeMeeting;
        this.dateMeeting = dateMeeting;
        this.typeMeeting = typeMeeting;
        this.stateMeeting = stateMeeting;
    }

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
