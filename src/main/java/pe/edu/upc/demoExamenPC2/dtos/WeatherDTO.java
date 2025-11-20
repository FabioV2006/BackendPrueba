package pe.edu.upc.demoExamenPC2.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public class WeatherDTO {
    private int idWeather;

    private String conditionWeather;

    private String ubicationWeather;

    private LocalTime timeWeather;

    private LocalDate dateWeather;

    private double temperatureWeather ;

    private double humidityWeather;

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
