package pe.edu.upc.demoExamenPC2.entiities;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "App")
public class App {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idApp;

    @Column(name = "nameApp",length = 45, nullable = false)
    private String nameApp;

    @Column(name = "stateApp",nullable = false)
    private Boolean stateApp;

    @Column(name ="licenseApp",length = 18,nullable = false)
    private String licenseApp;

    @Column(name = "implementationDateApp",nullable = false)
    private LocalDate implementationDateApp;

    @Column(name = "implementationAmountApp",nullable = false)
    private double implementationAmountApp;

    @Column(name = "typeApp",nullable = false,length = 15)
    private String typeApp;

    @ManyToOne
    @JoinColumn(name = "idArea")
    private Area area;

    public App() {
    }

    public App(int idApp, String nameApp, Boolean stateApp, String licenseApp, LocalDate implementationDateApp, double implementationAmountApp, String typeApp, Area area) {
        this.idApp = idApp;
        this.nameApp = nameApp;
        this.stateApp = stateApp;
        this.licenseApp = licenseApp;
        this.implementationDateApp = implementationDateApp;
        this.implementationAmountApp = implementationAmountApp;
        this.typeApp = typeApp;
        this.area = area;
    }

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
