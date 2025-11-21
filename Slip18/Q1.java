/*Q.1 Write a JAVA Program to implement built-in support (java.util.Observable) Weather 
station with members temperature, humidity, pressure and methods 
mesurmentsChanged(), setMesurment(), getTemperature(), getHumidity(), 
getPressure()  */
import java.util.Observable;
import java.util.Observer;

class WeatherData extends Observable {
    private float temperature;
    private float humidity;
    private float pressure;

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }

    public void setMeasurements(float t, float h, float p) {
        temperature = t;
        humidity = h;
        pressure = p;
        measurementsChanged();
    }

    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }
}

class CurrentConditionsDisplay implements Observer {
    private float temperature;
    private float humidity;
    private float pressure;

    public CurrentConditionsDisplay(Observable observable) {
        observable.addObserver(this);
    }

    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData) {
            WeatherData w = (WeatherData) obs;
            temperature = w.getTemperature();
            humidity = w.getHumidity();
            pressure = w.getPressure();
            display();
        }
    }

    void display() {
        System.out.println("Temp: " + temperature +
                           " Humidity: " + humidity +
                           " Pressure: " + pressure);
    }
}

public class Q1 {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();
        new CurrentConditionsDisplay(weatherData);

        weatherData.setMeasurements(30, 65, 1012);
        weatherData.setMeasurements(28, 70, 1008);
    }
}
