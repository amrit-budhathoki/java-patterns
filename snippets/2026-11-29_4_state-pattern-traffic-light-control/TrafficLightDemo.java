// Title: State Pattern - Traffic Light Control

// The State pattern allows an object to change its behavior based on its internal state.
// Use it when an object's behavior depends on its state and must change at runtime,
// avoiding large conditional statements and making state transitions explicit.

public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight();
        
        for (int i = 0; i < 9; i++) {
            light.proceed();
            System.out.println(light.getState());
        }
    }
}

interface TrafficLightState {
    void next(TrafficLight light);
    String getColor();
}

class RedLight implements TrafficLightState {
    @Override
    public void next(TrafficLight light) {
        light.setState(new GreenLight());
    }

    @Override
    public String getColor() {
        return "🔴 RED - Stop";
    }
}

class GreenLight implements TrafficLightState {
    @Override
    public void next(TrafficLight light) {
        light.setState(new YellowLight());
    }

    @Override
    public String getColor() {
        return "🟢 GREEN - Go";
    }
}

class YellowLight implements TrafficLightState {
    @Override
    public void next(TrafficLight light) {
        light.setState(new RedLight());
    }

    @Override
    public String getColor() {
        return "🟡 YELLOW - Prepare to Stop";
    }
}

class TrafficLight {
    private TrafficLightState state;

    TrafficLight() {
        this.state = new RedLight();
    }

    void setState(TrafficLightState state) {
        this.state = state;
    }

    void proceed() {
        state.next(this);
    }

    String getState() {
        return state.getColor();
    }
}
