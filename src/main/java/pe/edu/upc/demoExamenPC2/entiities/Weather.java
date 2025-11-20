package pe.edu.upc.demoExamenPC2.entiities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name = "Weather")
public class Weather {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idWeather;

    @Column(name = "conditionWeather",length = 25, nullable = false)
    private String conditionWeather;

    @Column(name = "ubicationWeather",length = 30, nullable = false)
    private String ubicationWeather;

    @Column(name = "timeWeather", nullable = false)
    private LocalTime timeWeather;

    @Column(name = "dateWeather",nullable = false)
    private LocalDate dateWeather;

    @Column(name = "temperatureWeather", nullable = false)
    private double temperatureWeather ;

    @Column(name = "humidityWeather",nullable = false)
    private double humidityWeather;

    public Weather() {
    }

    public Weather(int idWeather, String conditionWeather, String ubicationWeather, LocalTime timeWeather, LocalDate dateWeather, double temperatureWeather, double humidityWeather) {
        this.idWeather = idWeather;
        this.conditionWeather = conditionWeather;
        this.ubicationWeather = ubicationWeather;
        this.timeWeather = timeWeather;
        this.dateWeather = dateWeather;
        this.temperatureWeather = temperatureWeather;
        this.humidityWeather = humidityWeather;
    }

    public int getIdWeather() {
        return idWeather;
    }

    public void setIdWeather(int idWeather) {
        this.idWeather = idWeather;
    }

    public String getConditionWeather() {
        return conditionWeather;
    }

    public void setConditionWeather(String conditionWeather) {
        this.conditionWeather = conditionWeather;
    }

    public String getUbicationWeather() {
        return ubicationWeather;
    }

    public void setUbicationWeather(String ubicationWeather) {
        this.ubicationWeather = ubicationWeather;
    }

    public LocalTime getTimeWeather() {
        return timeWeather;
    }

    public void setTimeWeather(LocalTime timeWeather) {
        this.timeWeather = timeWeather;
    }

    public LocalDate getDateWeather() {
        return dateWeather;
    }

    public void setDateWeather(LocalDate dateWeather) {
        this.dateWeather = dateWeather;
    }

    public double getTemperatureWeather() {
        return temperatureWeather;
    }

    public void setTemperatureWeather(double temperatureWeather) {
        this.temperatureWeather = temperatureWeather;
    }

    public double getHumidityWeather() {
        return humidityWeather;
    }

    public void setHumidityWeather(double humidityWeather) {
        this.humidityWeather = humidityWeather;
    }
}
