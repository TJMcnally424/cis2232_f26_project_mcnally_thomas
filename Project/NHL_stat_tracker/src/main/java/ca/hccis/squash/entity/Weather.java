package ca.hccis.squash.entity;

/**
 * Entity class to hold the attributes of the bus pass related reports.
 * @author bjmaclean
 * @since 20241010
 */
public class Weather {
    private float longitude;
    private float latitude;
    private String weather;
    private String temperature;

    public String getTemperature() {return temperature;}

    public void setTemperature(String temperature) {this.temperature = temperature;}

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }
}
