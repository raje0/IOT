// Q.1 Write a JAVA Program to implement built-in support (java.util.Observable) Weather 
// station with members temperature, humidity, pressure and methods 
// mesurmentsChanged(), setMesurment(), getTemperature(), getHumidity(), 
// getPressure()  

import java.util.Observable;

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

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }
}

class CurrentDisplay implements java.util.Observer {
    public void update(Observable o, Object arg) {
        WeatherData w = (WeatherData) o;
        System.out.println("Temp: " + w.getTemperature() +
                           " Humidity: " + w.getHumidity() +
                           " Pressure: " + w.getPressure());
    }
}

public class Q1 {
    public static void main(String[] args) {
        WeatherData weather = new WeatherData();
        CurrentDisplay display = new CurrentDisplay();

        weather.addObserver(display);

        weather.setMeasurements(30.5f, 65.0f, 1012.3f);
        weather.setMeasurements(28.0f, 70.0f, 1009.5f);
    }
}













































