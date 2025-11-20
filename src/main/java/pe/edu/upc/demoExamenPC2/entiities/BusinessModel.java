package pe.edu.upc.demoExamenPC2.entiities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "businessModel")
public class BusinessModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idBusinessModel;

    @Column(name = "nameBusinessModel",length = 60, nullable = false)
    private String nameBusinessModel;

    @Column(name = "descriptionBusinessModel",length = 180, nullable = false)
    private String descriptionBusinessModel;

    @Column(name = "timeRegister", nullable = false)
    private LocalTime timeRegister;

    @Column(name = "dateRegister",nullable = false)
    private LocalDate dateRegister;

    @Column(name = "typeBusinessModel",length = 35, nullable = false)
    private String typeBusinessModel;

    @Column(name = "stateBusinessModel",nullable = false)
    private Boolean stateBusinessModel;

    public BusinessModel() {
    }

    public BusinessModel(int idBusinessModel, String nameBusinessModel, String descriptionBusinessModel, LocalTime timeRegister, LocalDate dateRegister, String typeBusinessModel, Boolean stateBusinessModel) {
        this.idBusinessModel = idBusinessModel;
        this.nameBusinessModel = nameBusinessModel;
        this.descriptionBusinessModel = descriptionBusinessModel;
        this.timeRegister = timeRegister;
        this.dateRegister = dateRegister;
        this.typeBusinessModel = typeBusinessModel;
        this.stateBusinessModel = stateBusinessModel;
    }

    public int getIdBusinessModel() {
        return idBusinessModel;
    }

    public void setIdBusinessModel(int idBusinessModel) {
        this.idBusinessModel = idBusinessModel;
    }

    public String getNameBusinessModel() {
        return nameBusinessModel;
    }

    public void setNameBusinessModel(String nameBusinessModel) {
        this.nameBusinessModel = nameBusinessModel;
    }

    public String getDescriptionBusinessModel() {
        return descriptionBusinessModel;
    }

    public void setDescriptionBusinessModel(String descriptionBusinessModel) {
        this.descriptionBusinessModel = descriptionBusinessModel;
    }

    public LocalTime getTimeRegister() {
        return timeRegister;
    }

    public void setTimeRegister(LocalTime timeRegister) {
        this.timeRegister = timeRegister;
    }

    public LocalDate getDateRegister() {
        return dateRegister;
    }

    public void setDateRegister(LocalDate dateRegister) {
        this.dateRegister = dateRegister;
    }

    public String getTypeBusinessModel() {
        return typeBusinessModel;
    }

    public void setTypeBusinessModel(String typeBusinessModel) {
        this.typeBusinessModel = typeBusinessModel;
    }

    public Boolean getStateBusinessModel() {
        return stateBusinessModel;
    }

    public void setStateBusinessModel(Boolean stateBusinessModel) {
        this.stateBusinessModel = stateBusinessModel;
    }
}

