package pe.edu.upc.demoExamenPC2.dtos;

import pe.edu.upc.demoExamenPC2.entiities.Area;

import java.time.LocalDate;

public class AppDTO {
    private int idApp;

    private String nameApp;

    private Boolean stateApp;

    private String licenseApp;

    private LocalDate implementationDateApp;

    private double implementationAmountApp;

    private String typeApp;

    private Area area;

    public int getIdApp() {
        return idApp;
    }

    public void setIdApp(int idApp) {
        this.idApp = idApp;
    }

    public String getNameApp() {
        return nameApp;
    }

    public void setNameApp(String nameApp) {
        this.nameApp = nameApp;
    }

    public Boolean getStateApp() {
        return stateApp;
    }

    public void setStateApp(Boolean stateApp) {
        this.stateApp = stateApp;
    }

    public String getLicenseApp() {
        return licenseApp;
    }

    public void setLicenseApp(String licenseApp) {
        this.licenseApp = licenseApp;
    }

    public LocalDate getImplementationDateApp() {
        return implementationDateApp;
    }

    public void setImplementationDateApp(LocalDate implementationDateApp) {
        this.implementationDateApp = implementationDateApp;
    }

    public double getImplementationAmountApp() {
        return implementationAmountApp;
    }

    public void setImplementationAmountApp(double implementationAmountApp) {
        this.implementationAmountApp = implementationAmountApp;
    }

    public String getTypeApp() {
        return typeApp;
    }

    public void setTypeApp(String typeApp) {
        this.typeApp = typeApp;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }
}
