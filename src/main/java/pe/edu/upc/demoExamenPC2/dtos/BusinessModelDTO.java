package pe.edu.upc.demoExamenPC2.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public class BusinessModelDTO {
    private int idBusinessModel;

    private String nameBusinessModel;

    private String descriptionBusinessModel;

    private LocalTime timeRegister;

    private LocalDate dateRegister;

    private String typeBusinessModel;

    private Boolean stateBusinessModel;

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
