// Title: Observer Pattern - Weather Station

// The Observer pattern defines a one-to-many relationship where multiple observers 
// automatically receive notifications when the subject's state changes. Use this when 
// you need loose coupling between objects and want changes in one object to trigger 
// updates in many dependent objects.

import java.util.*;

interface WeatherObserver {
    void update(double temperature, double humidity);
}

class WeatherStation {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private double temperature;
    private double humidity;

    public void attach(WeatherObserver observer) {
        observers.add(observer);
    }

    public void detach(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void setWeatherData(double temp, double humidity) {
        this.temperature = temp;
        this.humidity = humidity;
        notifyObservers();
    }

    private void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature, humidity);
        }
    }
}

class MobileApp implements WeatherObserver {
    private final String name;

    MobileApp(String name) {
        this.name = name;
    }

    @Override
    public void update(double temperature, double humidity) {
        System.out.println(name + " received update: " + temperature + "°C, " + humidity + "%");
    }
}

class WeatherDisplay implements WeatherObserver {
    private final String location;

    WeatherDisplay(String location) {
        this.location = location;
    }

    @Override
    public void update(double temperature, double humidity) {
        System.out.println("Display at " + location + " showing: " + temperature + "°C, " + humidity + "%");
    }
}

public class ObserverPatternDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        MobileApp app1 = new MobileApp("WeatherNow App");
        MobileApp app2 = new MobileApp("Climate Tracker App");
        WeatherDisplay display = new WeatherDisplay("Times Square");

        station.attach(app1);
        station.attach(app2);
        station.attach(display);

        System.out.println("--- Weather Update 1 ---");
        station.setWeatherData(22.5, 65);

        System.out.println("\n--- Detaching app2 ---");
        station.detach(app2);

        System.out.println("\n--- Weather Update 2 ---");
        station.setWeatherData(18.3, 72);
    }
}
